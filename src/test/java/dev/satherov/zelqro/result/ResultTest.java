package dev.satherov.zelqro.result;

import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

///
/// Checks the factories, the queries, the mappings, and the fallbacks of [Result].
///
public class ResultTest {
    
    @Test
    public void okHoldsValue() {
        Assertions.assertEquals(new Result.Ok<Integer, String>(1), Result.<Integer, String>ok(1));
    }
    
    @Test
    public void errHoldsError() {
        Assertions.assertEquals(new Result.Error<Integer, String>("bad"), Result.<Integer, String>error("bad"));
    }
    
    @Test
    public void okAllowsNullValue() {
        Assertions.assertNull(Result.<@Nullable String, String>ok(null).orElse("fallback"));
    }
    
    @Test
    public void attemptHoldsReturnedValue() {
        Assertions.assertEquals(Result.ok(1), Result.attempt(() -> 1));
        Assertions.assertEquals(Result.ok(null), Result.<@Nullable String>attempt(() -> null));
    }
    
    @Test
    public void attemptHoldsThrownException() {
        IOException checked = new IOException("bad");
        IllegalStateException unchecked = new IllegalStateException("bad");
        Assertions.assertEquals(Result.error(checked), Result.attempt(() -> { throw checked; }));
        Assertions.assertEquals(Result.error(unchecked), Result.attempt(() -> { throw unchecked; }));
        Assertions.assertFalse(Thread.currentThread().isInterrupted());
    }
    
    @Test
    public void attemptSetsInterruptFlagAgain() {
        InterruptedException interrupt = new InterruptedException();
        Result<Object, Exception> result = Result.attempt(() -> { throw interrupt; });
        
        // Clears the flag as well, so it doesn't leak into other tests.
        Assertions.assertTrue(Thread.interrupted());
        Assertions.assertEquals(Result.error(interrupt), result);
    }
    
    @Test
    public void attemptPropagatesErrors() {
        StackOverflowError error = new StackOverflowError();
        Assertions.assertSame(error, Assertions.assertThrows(StackOverflowError.class, () -> Result.attempt(() -> { throw error; }).isOk()));
    }
    
    @Test
    public void ofNullableFailsOnNullOnly() {
        Assertions.assertEquals(Result.ok(1), Result.ofNullable(1, () -> Assertions.fail("must not run")));
        Assertions.assertEquals(Result.error("missing"), Result.ofNullable(null, () -> "missing"));
    }
    
    @Test
    public void ofOptionalFailsOnEmptyOnly() {
        Assertions.assertEquals(Result.ok(1), Result.ofOptional(Optional.of(1), () -> Assertions.fail("must not run")));
        Assertions.assertEquals(Result.error("missing"), Result.ofOptional(Optional.empty(), () -> "missing"));
    }
    
    @Test
    public void allCollectsValuesInOrder() {
        List<Result<@Nullable Integer, String>> results = List.of(Result.ok(2), Result.ok(null), Result.ok(1));
        Assertions.assertEquals(Result.ok(Arrays.asList(2, null, 1)), Result.all(results));
    }
    
    @Test
    public void allOfNothingIsEmptySuccess() {
        Assertions.assertEquals(Result.ok(List.of()), Result.all(List.<Result<Integer, String>>of()));
    }
    
    @Test
    public void allHoldsFirstError() {
        List<Result<Integer, String>> results = List.of(Result.ok(1), Result.error("first"), Result.error("second"));
        Assertions.assertEquals(Result.error("first"), Result.all(results));
    }
    
    @Test
    public void allReturnsUnmodifiableList() {
        List<Integer> values = Result.all(List.of(Result.<Integer, String>ok(1))).orElseThrow(IllegalStateException::new);
        Assertions.assertThrows(UnsupportedOperationException.class, () -> values.add(2));
    }
    
    @Test
    public void isOkAndIsErrorTellCasesApart() {
        Assertions.assertTrue(Result.ok(null).isOk());
        Assertions.assertFalse(Result.ok(null).isError());
        Assertions.assertTrue(Result.error("bad").isError());
        Assertions.assertFalse(Result.error("bad").isOk());
    }
    
    @Test
    public void ifOkRunsOnSuccessOnly() {
        List<@Nullable Integer> seen = new ArrayList<>();
        Result.<@Nullable Integer, String>ok(1).ifOk(seen::add);
        Result.<@Nullable Integer, String>ok(null).ifOk(seen::add);
        Result.<@Nullable Integer, String>error("bad").ifOk(seen::add);
        Assertions.assertEquals(Arrays.asList(1, null), seen);
    }
    
    @Test
    public void ifErrorRunsOnFailureOnly() {
        List<String> seen = new ArrayList<>();
        Result.<Integer, String>ok(1).ifError(seen::add);
        Result.<Integer, String>error("bad").ifError(seen::add);
        Assertions.assertEquals(List.of("bad"), seen);
    }
    
    @Test
    public void mapChangesValueOfSuccess() {
        Assertions.assertEquals(Result.ok(2), Result.<Integer, String>ok(1).map(value -> value + 1));
    }
    
    @Test
    public void mapKeepsFailure() {
        Assertions.assertEquals(Result.error("bad"), Result.<Integer, String>error("bad").map(value -> value + 1));
    }
    
    @Test
    public void mapErrorChangesErrorOfFailure() {
        Assertions.assertEquals(Result.error(3), Result.<Integer, String>error("bad").mapError(String::length));
    }
    
    @Test
    public void mapErrorKeepsSuccess() {
        Assertions.assertEquals(Result.ok(1), Result.<Integer, String>ok(1).mapError(String::length));
    }
    
    @Test
    public void flatMapChainsSuccess() {
        Assertions.assertEquals(Result.error("odd"), Result.<Integer, String>ok(1).flatMap(value -> value % 2 == 0 ? Result.ok(value) : Result.error("odd")));
    }
    
    @Test
    public void flatMapAcceptsNarrowerResult() {
        Function<Integer, Result<Integer, String>> narrow = Result::ok;
        Result<Number, CharSequence> result = Result.<Integer, CharSequence>ok(1).flatMap(narrow);
        Assertions.assertEquals(Result.ok(1), result);
    }
    
    @Test
    public void flatMapSkipsFailure() {
        Assertions.assertEquals(Result.error("bad"), Result.<Integer, String>error("bad").flatMap(value -> Assertions.fail("must not run")));
    }
    
    @Test
    public void flatMapErrorRecoversFailure() {
        Assertions.assertEquals(Result.ok(3), Result.<Integer, String>error("bad").flatMapError(error -> Result.ok(error.length())));
    }
    
    @Test
    public void flatMapErrorChangesErrorType() {
        Function<String, Result<Integer, Integer>> narrow = error -> Result.error(error.length());
        Result<Number, Number> result = Result.<Number, String>error("bad").flatMapError(narrow);
        Assertions.assertEquals(Result.error(3), result);
    }
    
    @Test
    public void flatMapErrorSkipsSuccess() {
        Assertions.assertEquals(Result.ok(null), Result.<@Nullable Integer, String>ok(null).flatMapError(error -> Assertions.fail("must not run")));
    }
    
    @Test
    public void foldTakesBranchOfCase() {
        Assertions.assertEquals("ok 1", Result.<Integer, String>ok(1).fold(value -> "ok " + value, error -> "err " + error));
        Assertions.assertEquals("err bad", Result.<Integer, String>error("bad").fold(value -> "ok " + value, error -> "err " + error));
    }
    
    @Test
    public void orElseFallsBackOnFailureOnly() {
        Assertions.assertEquals(1, Result.<Integer, String>ok(1).orElse(0));
        Assertions.assertEquals(0, Result.<Integer, String>error("bad").orElse(0));
    }
    
    @Test
    public void orElseGetMapsError() {
        Assertions.assertEquals(1, Result.<Integer, String>ok(1).orElseGet(String::length));
        Assertions.assertEquals(3, Result.<Integer, String>error("bad").orElseGet(String::length));
    }
    
    @Test
    public void orElseThrowThrowsMappedError() {
        Assertions.assertEquals(1, Result.<Integer, String>ok(1).orElseThrow(IllegalStateException::new));
        IllegalStateException thrown = Assertions.assertThrows(IllegalStateException.class, () -> Result.<Integer, String>error("bad").orElseThrow(IllegalStateException::new));
        Assertions.assertEquals("bad", thrown.getMessage());
    }
    
    @Test
    public void toOptionalHoldsNonNullValueOnly() {
        Assertions.assertEquals(Optional.of(1), Result.<Integer, String>ok(1).toOptional());
        Assertions.assertEquals(Optional.empty(), Result.<@Nullable Integer, String>ok(null).toOptional());
        Assertions.assertEquals(Optional.empty(), Result.<Integer, String>error("bad").toOptional());
    }
    
    @Test
    public void switchExhaustsCasesWithoutDefault() {
        Result<Integer, String> result = Result.error("bad");
        String text = switch (result) {
            case Result.Ok(Integer value) -> "ok " + value;
            case Result.Error(String error) -> "err " + error;
        };
        
        Assertions.assertEquals("err bad", text);
    }
}
