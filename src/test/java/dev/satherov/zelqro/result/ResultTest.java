package dev.satherov.zelqro.result;

import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.function.Function;

///
/// Checks the factories, the mappings and the fallbacks of [Result].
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
        Assertions.assertEquals(Result.error("bad"), Result.<Integer, String>error("bad").flatMap(_ -> Assertions.fail("must not run")));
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
    public void switchExhaustsCasesWithoutDefault() {
        Result<Integer, String> result = Result.error("bad");
        String text = switch (result) {
            case Result.Ok(Integer value) -> "ok " + value;
            case Result.Error(String error) -> "err " + error;
        };
        
        Assertions.assertEquals("err bad", text);
    }
}
