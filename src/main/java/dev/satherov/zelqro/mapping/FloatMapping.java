package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import dev.satherov.zelqro.function.FloatFunction;
import dev.satherov.zelqro.predicate.FloatPredicate;

import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

///
/// Maps `float` values to new values if a condition on the value holds.
///
/// A `NaN` value fails every sign, zero, and range condition except not zero and not in range.
///
/// Both `0.0F` and `-0.0F` count as zero.
///
@UtilityClass
public class FloatMapping {
    
    // ========== PREDICATE ==========
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `float` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @see #mapNonNullIf(float, FloatPredicate, FloatFunction)
    /// @see #mapIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapNonNullIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIf(float value, FloatPredicate predicate, FloatFunction<? extends @Nullable RESULT> mapper) {
        return predicate.test(value) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `float` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(float, FloatPredicate, FloatFunction)
    /// @see #mapIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapNonNullIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIf(float value, FloatPredicate predicate, FloatFunction<? extends RESULT> mapper) {
        return predicate.test(value) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `float` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(float, FloatPredicate, FloatFunction)
    /// @see #mapNonNullIf(float, FloatPredicate, FloatFunction)
    /// @see #mapNonNullIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElse(float value, FloatPredicate predicate, FloatFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `float` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIf(float, FloatPredicate, FloatFunction)
    /// @see #mapNonNullIf(float, FloatPredicate, FloatFunction)
    /// @see #mapIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElse(float value, FloatPredicate predicate, FloatFunction<? extends RESULT> mapper, RESULT orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `float` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(float, FloatPredicate, FloatFunction)
    /// @see #mapNonNullIf(float, FloatPredicate, FloatFunction)
    /// @see #mapIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapNonNullIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapNonNullIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElseGet(float value, FloatPredicate predicate, FloatFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `float` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIf(float, FloatPredicate, FloatFunction)
    /// @see #mapNonNullIf(float, FloatPredicate, FloatFunction)
    /// @see #mapIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapNonNullIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElseGet(float value, FloatPredicate predicate, FloatFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the predicate returns `false`.
    ///
    /// @see #mapIf(float, FloatPredicate, FloatFunction)
    /// @see #mapNonNullIf(float, FloatPredicate, FloatFunction)
    /// @see #mapIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapNonNullIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfOrThrow(
            float value,
            FloatPredicate predicate,
            FloatFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the predicate returns `false`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(float, FloatPredicate, FloatFunction)
    /// @see #mapNonNullIf(float, FloatPredicate, FloatFunction)
    /// @see #mapIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapNonNullIfOrElse(float, FloatPredicate, FloatFunction, Object)
    /// @see #mapIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(float, FloatPredicate, FloatFunction, Supplier)
    /// @see #mapIfOrThrow(float, FloatPredicate, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfOrThrow(
            float value,
            FloatPredicate predicate,
            FloatFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== POSITIVE ==========
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @see #mapNonNullIfPositive(float, FloatFunction)
    /// @see #mapIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositive(float value, FloatFunction<? extends @Nullable RESULT> mapper) {
        return value > 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(float, FloatFunction)
    /// @see #mapIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfPositive(float value, FloatFunction<? extends RESULT> mapper) {
        return value > 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(float, FloatFunction)
    /// @see #mapNonNullIfPositive(float, FloatFunction)
    /// @see #mapNonNullIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElse(float value, FloatFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value > 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfPositive(float, FloatFunction)
    /// @see #mapNonNullIfPositive(float, FloatFunction)
    /// @see #mapIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElse(float value, FloatFunction<? extends RESULT> mapper, RESULT orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(float, FloatFunction)
    /// @see #mapNonNullIfPositive(float, FloatFunction)
    /// @see #mapIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElseGet(float value, FloatFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value > 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfPositive(float, FloatFunction)
    /// @see #mapNonNullIfPositive(float, FloatFunction)
    /// @see #mapIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElseGet(float value, FloatFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not positive.
    ///
    /// @see #mapIfPositive(float, FloatFunction)
    /// @see #mapNonNullIfPositive(float, FloatFunction)
    /// @see #mapIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfPositiveOrThrow(
            float value,
            FloatFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(float, FloatFunction)
    /// @see #mapNonNullIfPositive(float, FloatFunction)
    /// @see #mapIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfPositiveOrThrow(
            float value,
            FloatFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NEGATIVE ==========
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @see #mapNonNullIfNegative(float, FloatFunction)
    /// @see #mapIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegative(float value, FloatFunction<? extends @Nullable RESULT> mapper) {
        return value < 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(float, FloatFunction)
    /// @see #mapIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNegative(float value, FloatFunction<? extends RESULT> mapper) {
        return value < 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(float, FloatFunction)
    /// @see #mapNonNullIfNegative(float, FloatFunction)
    /// @see #mapNonNullIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElse(float value, FloatFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value < 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNegative(float, FloatFunction)
    /// @see #mapNonNullIfNegative(float, FloatFunction)
    /// @see #mapIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElse(float value, FloatFunction<? extends RESULT> mapper, RESULT orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(float, FloatFunction)
    /// @see #mapNonNullIfNegative(float, FloatFunction)
    /// @see #mapIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElseGet(float value, FloatFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value < 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNegative(float, FloatFunction)
    /// @see #mapNonNullIfNegative(float, FloatFunction)
    /// @see #mapIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElseGet(float value, FloatFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not negative.
    ///
    /// @see #mapIfNegative(float, FloatFunction)
    /// @see #mapNonNullIfNegative(float, FloatFunction)
    /// @see #mapIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNegativeOrThrow(
            float value,
            FloatFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(float, FloatFunction)
    /// @see #mapNonNullIfNegative(float, FloatFunction)
    /// @see #mapIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNegativeOrThrow(
            float value,
            FloatFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT POSITIVE ==========
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @see #mapNonNullIfNotPositive(float, FloatFunction)
    /// @see #mapIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositive(float value, FloatFunction<? extends @Nullable RESULT> mapper) {
        return value <= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(float, FloatFunction)
    /// @see #mapIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotPositive(float value, FloatFunction<? extends RESULT> mapper) {
        return value <= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(float, FloatFunction)
    /// @see #mapNonNullIfNotPositive(float, FloatFunction)
    /// @see #mapNonNullIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElse(float value, FloatFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value <= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotPositive(float, FloatFunction)
    /// @see #mapNonNullIfNotPositive(float, FloatFunction)
    /// @see #mapIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElse(float value, FloatFunction<? extends RESULT> mapper, RESULT orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(float, FloatFunction)
    /// @see #mapNonNullIfNotPositive(float, FloatFunction)
    /// @see #mapIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElseGet(float value, FloatFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value <= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotPositive(float, FloatFunction)
    /// @see #mapNonNullIfNotPositive(float, FloatFunction)
    /// @see #mapIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElseGet(float value, FloatFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is positive.
    ///
    /// @see #mapIfNotPositive(float, FloatFunction)
    /// @see #mapNonNullIfNotPositive(float, FloatFunction)
    /// @see #mapIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotPositiveOrThrow(
            float value,
            FloatFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(float, FloatFunction)
    /// @see #mapNonNullIfNotPositive(float, FloatFunction)
    /// @see #mapIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotPositiveOrThrow(
            float value,
            FloatFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT NEGATIVE ==========
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @see #mapNonNullIfNotNegative(float, FloatFunction)
    /// @see #mapIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegative(float value, FloatFunction<? extends @Nullable RESULT> mapper) {
        return value >= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(float, FloatFunction)
    /// @see #mapIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotNegative(float value, FloatFunction<? extends RESULT> mapper) {
        return value >= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(float, FloatFunction)
    /// @see #mapNonNullIfNotNegative(float, FloatFunction)
    /// @see #mapNonNullIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElse(float value, FloatFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value >= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotNegative(float, FloatFunction)
    /// @see #mapNonNullIfNotNegative(float, FloatFunction)
    /// @see #mapIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElse(float value, FloatFunction<? extends RESULT> mapper, RESULT orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(float, FloatFunction)
    /// @see #mapNonNullIfNotNegative(float, FloatFunction)
    /// @see #mapIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElseGet(float value, FloatFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value >= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotNegative(float, FloatFunction)
    /// @see #mapNonNullIfNotNegative(float, FloatFunction)
    /// @see #mapIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElseGet(float value, FloatFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is negative.
    ///
    /// @see #mapIfNotNegative(float, FloatFunction)
    /// @see #mapNonNullIfNotNegative(float, FloatFunction)
    /// @see #mapIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotNegativeOrThrow(
            float value,
            FloatFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(float, FloatFunction)
    /// @see #mapNonNullIfNotNegative(float, FloatFunction)
    /// @see #mapIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotNegativeOrThrow(
            float value,
            FloatFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== ZERO ==========
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @see #mapNonNullIfZero(float, FloatFunction)
    /// @see #mapIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZero(float value, FloatFunction<? extends @Nullable RESULT> mapper) {
        return value == 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(float, FloatFunction)
    /// @see #mapIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfZero(float value, FloatFunction<? extends RESULT> mapper) {
        return value == 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(float, FloatFunction)
    /// @see #mapNonNullIfZero(float, FloatFunction)
    /// @see #mapNonNullIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElse(float value, FloatFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value == 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfZero(float, FloatFunction)
    /// @see #mapNonNullIfZero(float, FloatFunction)
    /// @see #mapIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElse(float value, FloatFunction<? extends RESULT> mapper, RESULT orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(float, FloatFunction)
    /// @see #mapNonNullIfZero(float, FloatFunction)
    /// @see #mapIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElseGet(float value, FloatFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value == 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfZero(float, FloatFunction)
    /// @see #mapNonNullIfZero(float, FloatFunction)
    /// @see #mapIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElseGet(float value, FloatFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not zero.
    ///
    /// @see #mapIfZero(float, FloatFunction)
    /// @see #mapNonNullIfZero(float, FloatFunction)
    /// @see #mapIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfZeroOrThrow(
            float value,
            FloatFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(float, FloatFunction)
    /// @see #mapNonNullIfZero(float, FloatFunction)
    /// @see #mapIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfZeroOrThrow(
            float value,
            FloatFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT ZERO ==========
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @see #mapNonNullIfNotZero(float, FloatFunction)
    /// @see #mapIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZero(float value, FloatFunction<? extends @Nullable RESULT> mapper) {
        return value != 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(float, FloatFunction)
    /// @see #mapIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotZero(float value, FloatFunction<? extends RESULT> mapper) {
        return value != 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(float, FloatFunction)
    /// @see #mapNonNullIfNotZero(float, FloatFunction)
    /// @see #mapNonNullIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElse(float value, FloatFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value != 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotZero(float, FloatFunction)
    /// @see #mapNonNullIfNotZero(float, FloatFunction)
    /// @see #mapIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElse(float value, FloatFunction<? extends RESULT> mapper, RESULT orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(float, FloatFunction)
    /// @see #mapNonNullIfNotZero(float, FloatFunction)
    /// @see #mapIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElseGet(float value, FloatFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value != 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotZero(float, FloatFunction)
    /// @see #mapNonNullIfNotZero(float, FloatFunction)
    /// @see #mapIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElseGet(float value, FloatFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is zero.
    ///
    /// @see #mapIfNotZero(float, FloatFunction)
    /// @see #mapNonNullIfNotZero(float, FloatFunction)
    /// @see #mapIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotZeroOrThrow(
            float value,
            FloatFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(float, FloatFunction)
    /// @see #mapNonNullIfNotZero(float, FloatFunction)
    /// @see #mapIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(float, FloatFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(float, FloatFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotZeroOrThrow(
            float value,
            FloatFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== IN RANGE ==========
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @see #mapNonNullIfInRange(float, float, float, FloatFunction)
    /// @see #mapIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRange(float value, float min, float max, FloatFunction<? extends @Nullable RESULT> mapper) {
        return (value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfInRange(float, float, float, FloatFunction)
    /// @see #mapIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfInRange(float value, float min, float max, FloatFunction<? extends RESULT> mapper) {
        return (value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElse(float value, float min, float max, FloatFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfInRange(float, float, float, FloatFunction)
    /// @see #mapIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElse(float value, float min, float max, FloatFunction<? extends RESULT> mapper, RESULT orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfInRange(float, float, float, FloatFunction)
    /// @see #mapIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElseGet(float value, float min, float max, FloatFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfInRange(float, float, float, FloatFunction)
    /// @see #mapIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElseGet(float value, float min, float max, FloatFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is outside the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is outside the given range.
    ///
    /// @see #mapIfInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfInRange(float, float, float, FloatFunction)
    /// @see #mapIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfInRangeOrThrow(
            float value,
            float min,
            float max,
            FloatFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is outside the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is outside the given range.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfInRange(float, float, float, FloatFunction)
    /// @see #mapIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfInRangeOrThrow(
            float value,
            float min,
            float max,
            FloatFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT IN RANGE ==========
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @see #mapNonNullIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRange(float value, float min, float max, FloatFunction<? extends @Nullable RESULT> mapper) {
        return !(value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotInRange(float value, float min, float max, FloatFunction<? extends RESULT> mapper) {
        return !(value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElse(float value, float min, float max, FloatFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElse(float value, float min, float max, FloatFunction<? extends RESULT> mapper, RESULT orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElseGet(float value, float min, float max, FloatFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `float` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElseGet(float value, float min, float max, FloatFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is within the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is within the given range.
    ///
    /// @see #mapIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotInRangeOrThrow(
            float value,
            float min,
            float max,
            FloatFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `float` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `float` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is within the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is within the given range.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapNonNullIfNotInRange(float, float, float, FloatFunction)
    /// @see #mapIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(float, float, float, FloatFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(float, float, float, FloatFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(float, float, float, FloatFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotInRangeOrThrow(
            float value,
            float min,
            float max,
            FloatFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
}
