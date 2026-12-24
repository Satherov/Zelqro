package dev.satherov.zelqro.function;

import org.jspecify.annotations.Nullable;

import java.util.function.Function;

///
/// Represents a function that accepts an `int` argument and produces a result.
///
/// This is also a [java.util.function.IntFunction], so it can be passed wherever the JDK expects one.
///
/// @param <RESULT> The type of the result of the function.
///
@FunctionalInterface
public interface IntFunction<RESULT extends @Nullable Object> extends java.util.function.IntFunction<RESULT> {
    
    ///
    /// Applies this function to the given value.
    ///
    /// @param value The function argument.
    ///
    /// @return The function result.
    ///
    @Override
    RESULT apply(int value);
    
    ///
    /// @return A function that always returns its input argument.
    ///
    static IntFunction<Integer> identity() {
        return value -> value;
    }
    
    ///
    /// Returns a function that applies this function and then `after`.
    ///
    /// @param after The function to apply to the result of this function.
    ///
    /// @return The function that applies this function and then `after`.
    ///
    default <NEXT extends @Nullable Object> IntFunction<NEXT> andThen(Function<? super RESULT, ? extends NEXT> after) {
        return value -> after.apply(this.apply(value));
    }
    
    ///
    /// Returns a function that applies `before` and then this function.
    ///
    /// @param before The function to apply to the argument before this function.
    ///
    /// @return The function that applies `before` and then this function.
    ///
    default <SOURCE extends @Nullable Object> Function<SOURCE, RESULT> compose(java.util.function.ToIntFunction<? super SOURCE> before) {
        return value -> this.apply(before.applyAsInt(value));
    }
}
