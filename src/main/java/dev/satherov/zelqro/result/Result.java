package dev.satherov.zelqro.result;

import lombok.experimental.Accessors;

import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

///
/// A value that is either the result of an operation that succeeded or the error of one that failed.
///
/// Meant to be used for a failure the caller expects and decides on.
/// An exhaustive `switch` over [Result.Ok] and [Result.Error] needs no `default`.
///
/// @param <VALUE> The type of the value of a success.
/// @param <ERROR> The type of the error of a failure.
///
// @formatter:off
public sealed interface Result<VALUE extends @Nullable Object, ERROR>
        permits
            Result.Ok,
            Result.Error
{
// @formatter:on
    
    ///
    /// Creates a new success holding the given value.
    ///
    /// @param value The value of the success.
    ///
    /// @return The success.
    ///
    static <VALUE extends @Nullable Object, ERROR> Result<VALUE, ERROR> ok(VALUE value) {
        return new Result.Ok<>(value);
    }
    
    ///
    /// Creates a new failure holding the given error.
    ///
    /// @param error The error of the failure.
    ///
    /// @return The failure.
    ///
    static <VALUE extends @Nullable Object, ERROR> Result<VALUE, ERROR> error(ERROR error) {
        return new Result.Error<>(error);
    }
    
    ///
    /// Creates the result of running the given operation, which is a failure if the operation throws an exception.
    ///
    /// A `Throwable` that is not an `Exception` is not caught.
    ///
    /// If the operation throws an `InterruptedException`, the interrupt flag of the current thread will be set again.
    ///
    /// @param operation The operation to run.
    ///
    /// @return The success holding the returned value, or the failure holding the thrown exception.
    ///
    static <VALUE extends @Nullable Object> Result<VALUE, Exception> attempt(Callable<? extends VALUE> operation) {
        try {
            return Result.ok(operation.call());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            return Result.error(exception);
        } catch (Exception exception) {
            return Result.error(exception);
        }
    }
    
    ///
    /// Creates a success holding the given value, or a failure if the value is `null`.
    ///
    /// @param value The value of the success.
    /// @param error The supplier of the error, only called if the value is `null`.
    ///
    /// @return The success holding the value, or the failure holding the supplied error.
    ///
    static <VALUE, ERROR> Result<VALUE, ERROR> ofNullable(@Nullable VALUE value, Supplier<? extends ERROR> error) {
        return value == null ? Result.error(error.get()) : Result.ok(value);
    }
    
    ///
    /// Creates a success holding the value of the given `Optional`, or a failure if the `Optional` is empty.
    ///
    /// @param value The `Optional` holding the value of the success.
    /// @param error The supplier of the error, only called if the `Optional` is empty.
    ///
    /// @return The success holding the value, or the failure holding the supplied error.
    ///
    static <VALUE, ERROR> Result<VALUE, ERROR> ofOptional(Optional<? extends VALUE> value, Supplier<? extends ERROR> error) {
        return Result.ofNullable(value.orElse(null), error);
    }
    
    ///
    /// Combines the given results into one result holding all of their values.
    ///
    /// If the collection is empty, the list will be empty as well.
    ///
    /// @param results The results to combine.
    ///
    /// @return The success holding the values in encounter order, or the failure holding the first error.
    ///
    static <VALUE extends @Nullable Object, ERROR> Result<@Unmodifiable List<VALUE>, ERROR> all(Collection<? extends Result<? extends VALUE, ? extends ERROR>> results) {
        List<VALUE> values = new ArrayList<>(results.size());
        for (Result<? extends VALUE, ? extends ERROR> result : results) {
            switch (result) {
                case Result.Ok(VALUE value) -> values.add(value);
                case Result.Error(ERROR error) -> {
                    return Result.error(error);
                }
            }
        }
        
        return Result.ok(Collections.unmodifiableList(values));
    }
    
    ///
    /// @return `true` if this is a success.
    ///
    default boolean isOk() {
        return this instanceof Result.Ok<?, ?>;
    }
    
    ///
    /// @return `true` if this is a failure.
    ///
    default boolean isError() {
        return this instanceof Result.Error<?, ?>;
    }
    
    ///
    /// Runs the given action on the value of a success.
    ///
    /// Does nothing if this is a failure.
    ///
    /// @param action The action to run on the value.
    ///
    default void ifOk(Consumer<? super VALUE> action) {
        if (this instanceof Result.Ok(VALUE value)) {
            action.accept(value);
        }
    }
    
    ///
    /// Runs the given action on the error of a failure.
    ///
    /// Does nothing if this is a success.
    ///
    /// @param action The action to run on the error.
    ///
    default void ifError(Consumer<? super ERROR> action) {
        if (this instanceof Result.Error(ERROR error)) {
            action.accept(error);
        }
    }
    
    ///
    /// Maps the value of a success and keeps a failure as it is.
    ///
    /// @param mapper The function to apply to the value.
    ///
    /// @return The success holding the mapped value, or the failure with the same error.
    ///
    default <NEXT extends @Nullable Object> Result<NEXT, ERROR> map(Function<? super VALUE, ? extends NEXT> mapper) {
        return switch (this) {
            case Result.Ok(VALUE value) -> Result.ok(mapper.apply(value));
            case Result.Error(ERROR error) -> Result.error(error);
        };
    }
    
    ///
    /// Maps the error of a failure and keeps a success as it is.
    ///
    /// @param mapper The function to apply to the error.
    ///
    /// @return The failure holding the mapped error, or the success with the same value.
    ///
    default <NEXT> Result<VALUE, NEXT> mapError(Function<? super ERROR, ? extends NEXT> mapper) {
        return switch (this) {
            case Result.Ok(VALUE value) -> Result.ok(value);
            case Result.Error(ERROR error) -> Result.error(mapper.apply(error));
        };
    }
    
    ///
    /// Runs the next operation on the value of a success and keeps a failure as it is.
    ///
    /// @param mapper The operation to run on the value.
    ///
    /// @return The result of the operation, or the failure with the same error.
    ///
    @SuppressWarnings("unchecked")
    default <NEXT extends @Nullable Object> Result<NEXT, ERROR> flatMap(Function<? super VALUE, ? extends Result<? extends NEXT, ? extends ERROR>> mapper) {
        // The cast is safe, since a result is immutable and only hands out its value or its error.
        return switch (this) {
            case Result.Ok(VALUE value) -> (Result<NEXT, ERROR>) mapper.apply(value);
            case Result.Error(ERROR error) -> Result.error(error);
        };
    }
    
    ///
    /// Runs the next operation on the error of a failure and keeps a success as it is.
    ///
    /// @param mapper The operation to run on the error.
    ///
    /// @return The result of the operation, or the success with the same value.
    ///
    @SuppressWarnings("unchecked")
    default <NEXT> Result<VALUE, NEXT> flatMapError(Function<? super ERROR, ? extends Result<? extends VALUE, ? extends NEXT>> mapper) {
        // The cast is safe, since a result is immutable and only hands out its value or its error.
        return switch (this) {
            case Result.Ok(VALUE value) -> Result.ok(value);
            case Result.Error(ERROR error) -> (Result<VALUE, NEXT>) mapper.apply(error);
        };
    }
    
    ///
    /// Maps either the value or the error into one type.
    ///
    /// @param okMapper The function to apply to the value of a success.
    /// @param errorMapper The function to apply to the error of a failure.
    ///
    /// @return The mapped value or the mapped error.
    ///
    default <RESULT extends @Nullable Object> RESULT fold(Function<? super VALUE, ? extends RESULT> okMapper, Function<? super ERROR, ? extends RESULT> errorMapper) {
        return switch (this) {
            case Result.Ok(VALUE value) -> okMapper.apply(value);
            case Result.Error(ERROR error) -> errorMapper.apply(error);
        };
    }
    
    ///
    /// Gets the value of a success, or the given fallback for a failure.
    ///
    /// @param fallback The value to return for a failure.
    ///
    /// @return The value or the fallback.
    ///
    default VALUE orElse(VALUE fallback) {
        return switch (this) {
            case Result.Ok(VALUE value) -> value;
            case Result.Error(ERROR error) -> fallback;
        };
    }
    
    ///
    /// Gets the value of a success, or the value mapped from the error of a failure.
    ///
    /// @param fallback The function to apply to the error.
    ///
    /// @return The value or the mapped error.
    ///
    default VALUE orElseGet(Function<? super ERROR, ? extends VALUE> fallback) {
        return switch (this) {
            case Result.Ok(VALUE value) -> value;
            case Result.Error(ERROR error) -> fallback.apply(error);
        };
    }
    
    ///
    /// Gets the value of a success, or throws the exception mapped from the error of a failure.
    ///
    /// @param exception The function to apply to the error.
    ///
    /// @return The value.
    ///
    /// @throws EXCEPTION If this is a failure.
    ///
    default <EXCEPTION extends Throwable> VALUE orElseThrow(Function<? super ERROR, ? extends EXCEPTION> exception) throws EXCEPTION {
        return switch (this) {
            case Result.Ok(VALUE value) -> value;
            case Result.Error(ERROR error) -> throw exception.apply(error);
        };
    }
    
    ///
    /// Gets the value of a success as an `Optional`.
    ///
    /// @return The `Optional` of the value, or an empty `Optional` if this is a failure or the value is `null`.
    ///
    default Optional<@NonNull VALUE> toOptional() {
        return switch (this) {
            case Result.Ok(VALUE value) -> Optional.ofNullable(value);
            case Result.Error(ERROR error) -> Optional.empty();
        };
    }
    
    ///
    /// The result of an operation that succeeded.
    ///
    /// @param value The value of the success.
    ///
    /// @param <VALUE> The type of the value.
    /// @param <ERROR> The type of the error a failure would hold.
    ///
    @Accessors(fluent = true)
    record Ok<VALUE extends @Nullable Object, ERROR>(VALUE value) implements Result<VALUE, ERROR> { }
    
    ///
    /// The error of an operation that failed.
    ///
    /// @param error The error of the failure.
    ///
    /// @param <VALUE> The type of the value a success would hold.
    /// @param <ERROR> The type of the error.
    ///
    @Accessors(fluent = true)
    record Error<VALUE extends @Nullable Object, ERROR>(ERROR error) implements Result<VALUE, ERROR> { }
}
