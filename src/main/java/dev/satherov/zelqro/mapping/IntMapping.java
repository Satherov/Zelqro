package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.Supplier;

///
/// Maps `int` values to new values if a condition on the value holds.
///
@UtilityClass
public class IntMapping {
    
    // ========== PREDICATE ==========
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `int` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @see #mapNonNullIf(int, IntPredicate, IntFunction)
    /// @see #mapIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapNonNullIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIf(int value, IntPredicate predicate, IntFunction<? extends @Nullable RESULT> mapper) {
        return predicate.test(value) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `int` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(int, IntPredicate, IntFunction)
    /// @see #mapIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapNonNullIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIf(int value, IntPredicate predicate, IntFunction<? extends RESULT> mapper) {
        return predicate.test(value) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `int` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(int, IntPredicate, IntFunction)
    /// @see #mapNonNullIf(int, IntPredicate, IntFunction)
    /// @see #mapNonNullIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElse(int value, IntPredicate predicate, IntFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `int` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIf(int, IntPredicate, IntFunction)
    /// @see #mapNonNullIf(int, IntPredicate, IntFunction)
    /// @see #mapIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElse(int value, IntPredicate predicate, IntFunction<? extends RESULT> mapper, RESULT orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `int` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(int, IntPredicate, IntFunction)
    /// @see #mapNonNullIf(int, IntPredicate, IntFunction)
    /// @see #mapIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapNonNullIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapNonNullIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElseGet(int value, IntPredicate predicate, IntFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `int` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIf(int, IntPredicate, IntFunction)
    /// @see #mapNonNullIf(int, IntPredicate, IntFunction)
    /// @see #mapIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapNonNullIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElseGet(int value, IntPredicate predicate, IntFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the predicate returns `false`.
    ///
    /// @see #mapIf(int, IntPredicate, IntFunction)
    /// @see #mapNonNullIf(int, IntPredicate, IntFunction)
    /// @see #mapIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapNonNullIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfOrThrow(
            int value,
            IntPredicate predicate,
            IntFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the predicate returns `false`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(int, IntPredicate, IntFunction)
    /// @see #mapNonNullIf(int, IntPredicate, IntFunction)
    /// @see #mapIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapNonNullIfOrElse(int, IntPredicate, IntFunction, Object)
    /// @see #mapIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(int, IntPredicate, IntFunction, Supplier)
    /// @see #mapIfOrThrow(int, IntPredicate, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfOrThrow(
            int value,
            IntPredicate predicate,
            IntFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== POSITIVE ==========
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @see #mapNonNullIfPositive(int, IntFunction)
    /// @see #mapIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositive(int value, IntFunction<? extends @Nullable RESULT> mapper) {
        return value > 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(int, IntFunction)
    /// @see #mapIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfPositive(int value, IntFunction<? extends RESULT> mapper) {
        return value > 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(int, IntFunction)
    /// @see #mapNonNullIfPositive(int, IntFunction)
    /// @see #mapNonNullIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElse(int value, IntFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value > 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfPositive(int, IntFunction)
    /// @see #mapNonNullIfPositive(int, IntFunction)
    /// @see #mapIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElse(int value, IntFunction<? extends RESULT> mapper, RESULT orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(int, IntFunction)
    /// @see #mapNonNullIfPositive(int, IntFunction)
    /// @see #mapIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElseGet(int value, IntFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value > 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfPositive(int, IntFunction)
    /// @see #mapNonNullIfPositive(int, IntFunction)
    /// @see #mapIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElseGet(int value, IntFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not positive.
    ///
    /// @see #mapIfPositive(int, IntFunction)
    /// @see #mapNonNullIfPositive(int, IntFunction)
    /// @see #mapIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfPositiveOrThrow(
            int value,
            IntFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(int, IntFunction)
    /// @see #mapNonNullIfPositive(int, IntFunction)
    /// @see #mapIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfPositiveOrThrow(
            int value,
            IntFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NEGATIVE ==========
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @see #mapNonNullIfNegative(int, IntFunction)
    /// @see #mapIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegative(int value, IntFunction<? extends @Nullable RESULT> mapper) {
        return value < 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(int, IntFunction)
    /// @see #mapIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNegative(int value, IntFunction<? extends RESULT> mapper) {
        return value < 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(int, IntFunction)
    /// @see #mapNonNullIfNegative(int, IntFunction)
    /// @see #mapNonNullIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElse(int value, IntFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value < 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNegative(int, IntFunction)
    /// @see #mapNonNullIfNegative(int, IntFunction)
    /// @see #mapIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElse(int value, IntFunction<? extends RESULT> mapper, RESULT orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(int, IntFunction)
    /// @see #mapNonNullIfNegative(int, IntFunction)
    /// @see #mapIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElseGet(int value, IntFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value < 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNegative(int, IntFunction)
    /// @see #mapNonNullIfNegative(int, IntFunction)
    /// @see #mapIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElseGet(int value, IntFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not negative.
    ///
    /// @see #mapIfNegative(int, IntFunction)
    /// @see #mapNonNullIfNegative(int, IntFunction)
    /// @see #mapIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNegativeOrThrow(
            int value,
            IntFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(int, IntFunction)
    /// @see #mapNonNullIfNegative(int, IntFunction)
    /// @see #mapIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNegativeOrThrow(
            int value,
            IntFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT POSITIVE ==========
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @see #mapNonNullIfNotPositive(int, IntFunction)
    /// @see #mapIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositive(int value, IntFunction<? extends @Nullable RESULT> mapper) {
        return value <= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(int, IntFunction)
    /// @see #mapIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotPositive(int value, IntFunction<? extends RESULT> mapper) {
        return value <= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(int, IntFunction)
    /// @see #mapNonNullIfNotPositive(int, IntFunction)
    /// @see #mapNonNullIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElse(int value, IntFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value <= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotPositive(int, IntFunction)
    /// @see #mapNonNullIfNotPositive(int, IntFunction)
    /// @see #mapIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElse(int value, IntFunction<? extends RESULT> mapper, RESULT orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(int, IntFunction)
    /// @see #mapNonNullIfNotPositive(int, IntFunction)
    /// @see #mapIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElseGet(int value, IntFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value <= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotPositive(int, IntFunction)
    /// @see #mapNonNullIfNotPositive(int, IntFunction)
    /// @see #mapIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElseGet(int value, IntFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is positive.
    ///
    /// @see #mapIfNotPositive(int, IntFunction)
    /// @see #mapNonNullIfNotPositive(int, IntFunction)
    /// @see #mapIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotPositiveOrThrow(
            int value,
            IntFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(int, IntFunction)
    /// @see #mapNonNullIfNotPositive(int, IntFunction)
    /// @see #mapIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(int, IntFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotPositiveOrThrow(
            int value,
            IntFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT NEGATIVE ==========
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @see #mapNonNullIfNotNegative(int, IntFunction)
    /// @see #mapIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegative(int value, IntFunction<? extends @Nullable RESULT> mapper) {
        return value >= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(int, IntFunction)
    /// @see #mapIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotNegative(int value, IntFunction<? extends RESULT> mapper) {
        return value >= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(int, IntFunction)
    /// @see #mapNonNullIfNotNegative(int, IntFunction)
    /// @see #mapNonNullIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElse(int value, IntFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value >= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotNegative(int, IntFunction)
    /// @see #mapNonNullIfNotNegative(int, IntFunction)
    /// @see #mapIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElse(int value, IntFunction<? extends RESULT> mapper, RESULT orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(int, IntFunction)
    /// @see #mapNonNullIfNotNegative(int, IntFunction)
    /// @see #mapIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElseGet(int value, IntFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value >= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotNegative(int, IntFunction)
    /// @see #mapNonNullIfNotNegative(int, IntFunction)
    /// @see #mapIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElseGet(int value, IntFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is negative.
    ///
    /// @see #mapIfNotNegative(int, IntFunction)
    /// @see #mapNonNullIfNotNegative(int, IntFunction)
    /// @see #mapIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotNegativeOrThrow(
            int value,
            IntFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(int, IntFunction)
    /// @see #mapNonNullIfNotNegative(int, IntFunction)
    /// @see #mapIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(int, IntFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotNegativeOrThrow(
            int value,
            IntFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== ZERO ==========
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @see #mapNonNullIfZero(int, IntFunction)
    /// @see #mapIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZero(int value, IntFunction<? extends @Nullable RESULT> mapper) {
        return value == 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(int, IntFunction)
    /// @see #mapIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfZero(int value, IntFunction<? extends RESULT> mapper) {
        return value == 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(int, IntFunction)
    /// @see #mapNonNullIfZero(int, IntFunction)
    /// @see #mapNonNullIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElse(int value, IntFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value == 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfZero(int, IntFunction)
    /// @see #mapNonNullIfZero(int, IntFunction)
    /// @see #mapIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElse(int value, IntFunction<? extends RESULT> mapper, RESULT orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(int, IntFunction)
    /// @see #mapNonNullIfZero(int, IntFunction)
    /// @see #mapIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElseGet(int value, IntFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value == 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfZero(int, IntFunction)
    /// @see #mapNonNullIfZero(int, IntFunction)
    /// @see #mapIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElseGet(int value, IntFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not zero.
    ///
    /// @see #mapIfZero(int, IntFunction)
    /// @see #mapNonNullIfZero(int, IntFunction)
    /// @see #mapIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfZeroOrThrow(
            int value,
            IntFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(int, IntFunction)
    /// @see #mapNonNullIfZero(int, IntFunction)
    /// @see #mapIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfZeroOrThrow(
            int value,
            IntFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT ZERO ==========
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @see #mapNonNullIfNotZero(int, IntFunction)
    /// @see #mapIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZero(int value, IntFunction<? extends @Nullable RESULT> mapper) {
        return value != 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(int, IntFunction)
    /// @see #mapIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotZero(int value, IntFunction<? extends RESULT> mapper) {
        return value != 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(int, IntFunction)
    /// @see #mapNonNullIfNotZero(int, IntFunction)
    /// @see #mapNonNullIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElse(int value, IntFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value != 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotZero(int, IntFunction)
    /// @see #mapNonNullIfNotZero(int, IntFunction)
    /// @see #mapIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElse(int value, IntFunction<? extends RESULT> mapper, RESULT orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(int, IntFunction)
    /// @see #mapNonNullIfNotZero(int, IntFunction)
    /// @see #mapIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElseGet(int value, IntFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value != 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotZero(int, IntFunction)
    /// @see #mapNonNullIfNotZero(int, IntFunction)
    /// @see #mapIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElseGet(int value, IntFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is zero.
    ///
    /// @see #mapIfNotZero(int, IntFunction)
    /// @see #mapNonNullIfNotZero(int, IntFunction)
    /// @see #mapIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotZeroOrThrow(
            int value,
            IntFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(int, IntFunction)
    /// @see #mapNonNullIfNotZero(int, IntFunction)
    /// @see #mapIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(int, IntFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(int, IntFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotZeroOrThrow(
            int value,
            IntFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== IN RANGE ==========
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @see #mapNonNullIfInRange(int, int, int, IntFunction)
    /// @see #mapIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRange(int value, int min, int max, IntFunction<? extends @Nullable RESULT> mapper) {
        return (value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfInRange(int, int, int, IntFunction)
    /// @see #mapIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfInRange(int value, int min, int max, IntFunction<? extends RESULT> mapper) {
        return (value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElse(int value, int min, int max, IntFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfInRange(int, int, int, IntFunction)
    /// @see #mapIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElse(int value, int min, int max, IntFunction<? extends RESULT> mapper, RESULT orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfInRange(int, int, int, IntFunction)
    /// @see #mapIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElseGet(int value, int min, int max, IntFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfInRange(int, int, int, IntFunction)
    /// @see #mapIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElseGet(int value, int min, int max, IntFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is outside the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is outside the given range.
    ///
    /// @see #mapIfInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfInRange(int, int, int, IntFunction)
    /// @see #mapIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfInRangeOrThrow(
            int value,
            int min,
            int max,
            IntFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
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
    /// @see #mapIfInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfInRange(int, int, int, IntFunction)
    /// @see #mapIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfInRangeOrThrow(
            int value,
            int min,
            int max,
            IntFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT IN RANGE ==========
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @see #mapNonNullIfNotInRange(int, int, int, IntFunction)
    /// @see #mapIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRange(int value, int min, int max, IntFunction<? extends @Nullable RESULT> mapper) {
        return !(value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotInRange(int, int, int, IntFunction)
    /// @see #mapIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotInRange(int value, int min, int max, IntFunction<? extends RESULT> mapper) {
        return !(value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfNotInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElse(int value, int min, int max, IntFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfNotInRange(int, int, int, IntFunction)
    /// @see #mapIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElse(int value, int min, int max, IntFunction<? extends RESULT> mapper, RESULT orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfNotInRange(int, int, int, IntFunction)
    /// @see #mapIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElseGet(int value, int min, int max, IntFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `int` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfNotInRange(int, int, int, IntFunction)
    /// @see #mapIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElseGet(int value, int min, int max, IntFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is within the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is within the given range.
    ///
    /// @see #mapIfNotInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfNotInRange(int, int, int, IntFunction)
    /// @see #mapIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotInRangeOrThrow(
            int value,
            int min,
            int max,
            IntFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `int` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `int` value to map.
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
    /// @see #mapIfNotInRange(int, int, int, IntFunction)
    /// @see #mapNonNullIfNotInRange(int, int, int, IntFunction)
    /// @see #mapIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(int, int, int, IntFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(int, int, int, IntFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(int, int, int, IntFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotInRangeOrThrow(
            int value,
            int min,
            int max,
            IntFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
}
