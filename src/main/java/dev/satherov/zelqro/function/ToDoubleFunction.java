package dev.satherov.zelqro.function;

import org.jspecify.annotations.Nullable;

import java.util.function.Function;

///
/// Represents a function that accepts one argument and produces a `double` result.
///
/// This is also a [java.util.function.ToDoubleFunction], so it can be passed wherever the JDK expects one.
///
/// @param <INPUT> The type of the input to the function.
///
@FunctionalInterface
public interface ToDoubleFunction<INPUT extends @Nullable Object> extends java.util.function.ToDoubleFunction<INPUT> {
    
    ///
    /// Applies this function to the given value.
    ///
    /// @param value The function argument.
    ///
    /// @return The function result.
    ///
    @Override
    double applyAsDouble(INPUT value);
    
    ///
    /// Returns a function that applies `before` and then this function.
    ///
    /// @param before The function to apply to the argument before this function.
    ///
    /// @return The function that applies `before` and then this function.
    ///
    default <SOURCE extends @Nullable Object> ToDoubleFunction<SOURCE> compose(Function<? super SOURCE, ? extends INPUT> before) {
        return value -> this.applyAsDouble(before.apply(value));
    }
    
    ///
    /// Returns a function that applies this function and then `after`.
    ///
    /// @param after The function to apply to the result of this function.
    ///
    /// @return The function that applies this function and then `after`.
    ///
    default <NEXT extends @Nullable Object> Function<INPUT, NEXT> andThen(java.util.function.DoubleFunction<? extends NEXT> after) {
        return value -> after.apply(this.applyAsDouble(value));
    }
}
