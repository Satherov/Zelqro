package dev.satherov.zelqro.function;

import org.jspecify.annotations.Nullable;

import java.util.function.Function;

///
/// Represents a function that accepts a `short` argument and produces a result.
///
/// @param <RESULT> The type of the result of the function.
///
@FunctionalInterface
public interface ShortFunction<RESULT extends @Nullable Object> {
    
    ///
    /// Applies this function to the given value.
    ///
    /// @param value The function argument.
    ///
    /// @return The function result.
    ///
    RESULT apply(short value);
    
    ///
    /// @return A function that always returns its input argument.
    ///
    static ShortFunction<Short> identity() {
        return value -> value;
    }
    
    ///
    /// Returns a function that applies this function and then `after`.
    ///
    /// @param after The function to apply to the result of this function.
    ///
    /// @return The function that applies this function and then `after`.
    ///
    default <NEXT extends @Nullable Object> ShortFunction<NEXT> andThen(Function<? super RESULT, ? extends NEXT> after) {
        return value -> after.apply(this.apply(value));
    }
    
    ///
    /// Returns a function that applies `before` and then this function.
    ///
    /// @param before The function to apply to the argument before this function.
    ///
    /// @return The function that applies `before` and then this function.
    ///
    default <SOURCE extends @Nullable Object> Function<SOURCE, RESULT> compose(ToShortFunction<? super SOURCE> before) {
        return value -> this.apply(before.applyAsShort(value));
    }
}
