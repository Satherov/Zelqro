package dev.satherov.zelqro.result;

import lombok.experimental.Accessors;

import org.jspecify.annotations.Nullable;

import java.util.function.Function;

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
            case Result.Error(_) -> fallback;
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
