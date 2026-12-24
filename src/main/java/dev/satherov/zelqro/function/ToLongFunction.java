package dev.satherov.zelqro.function;

import org.jspecify.annotations.Nullable;

import java.util.function.Function;

///
/// Represents a function that accepts one argument and produces a `long` result.
///
/// This is also a [java.util.function.ToLongFunction], so it can be passed wherever the JDK expects one.
///
/// @param <INPUT> The type of the input to the function.
///
@FunctionalInterface
public interface ToLongFunction<INPUT extends @Nullable Object> extends java.util.function.ToLongFunction<INPUT> {
    
    ///
    /// Applies this function to the given value.
    ///
    /// @param value The function argument.
    ///
    /// @return The function result.
    ///
    @Override
    long applyAsLong(INPUT value);
    
    ///
    /// Returns a function that applies `before` and then this function.
    ///
    /// @param before The function to apply to the argument before this function.
    ///
    /// @return The function that applies `before` and then this function.
    ///
    default <SOURCE extends @Nullable Object> ToLongFunction<SOURCE> compose(Function<? super SOURCE, ? extends INPUT> before) {
        return value -> this.applyAsLong(before.apply(value));
    }
    
    ///
    /// Returns a function that applies this function and then `after`.
    ///
    /// @param after The function to apply to the result of this function.
    ///
    /// @return The function that applies this function and then `after`.
    ///
    default <NEXT extends @Nullable Object> Function<INPUT, NEXT> andThen(java.util.function.LongFunction<? extends NEXT> after) {
        return value -> after.apply(this.applyAsLong(value));
    }
}
