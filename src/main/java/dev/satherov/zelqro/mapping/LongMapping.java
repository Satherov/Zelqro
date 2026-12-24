package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.Supplier;

///
/// Maps `long` values to new values if a condition on the value holds.
///
@UtilityClass
public class LongMapping {
    
    // ========== PREDICATE ==========
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `long` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @see #mapNonNullIf(long, LongPredicate, LongFunction)
    /// @see #mapIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapNonNullIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIf(long value, LongPredicate predicate, LongFunction<? extends @Nullable RESULT> mapper) {
        return predicate.test(value) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `long` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(long, LongPredicate, LongFunction)
    /// @see #mapIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapNonNullIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIf(long value, LongPredicate predicate, LongFunction<? extends RESULT> mapper) {
        return predicate.test(value) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `long` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(long, LongPredicate, LongFunction)
    /// @see #mapNonNullIf(long, LongPredicate, LongFunction)
    /// @see #mapNonNullIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElse(long value, LongPredicate predicate, LongFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `long` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIf(long, LongPredicate, LongFunction)
    /// @see #mapNonNullIf(long, LongPredicate, LongFunction)
    /// @see #mapIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElse(long value, LongPredicate predicate, LongFunction<? extends RESULT> mapper, RESULT orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `long` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(long, LongPredicate, LongFunction)
    /// @see #mapNonNullIf(long, LongPredicate, LongFunction)
    /// @see #mapIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapNonNullIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapNonNullIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElseGet(long value, LongPredicate predicate, LongFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `long` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIf(long, LongPredicate, LongFunction)
    /// @see #mapNonNullIf(long, LongPredicate, LongFunction)
    /// @see #mapIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapNonNullIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElseGet(long value, LongPredicate predicate, LongFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the predicate returns `false`.
    ///
    /// @see #mapIf(long, LongPredicate, LongFunction)
    /// @see #mapNonNullIf(long, LongPredicate, LongFunction)
    /// @see #mapIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapNonNullIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfOrThrow(
            long value,
            LongPredicate predicate,
            LongFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the predicate returns `false`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(long, LongPredicate, LongFunction)
    /// @see #mapNonNullIf(long, LongPredicate, LongFunction)
    /// @see #mapIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapNonNullIfOrElse(long, LongPredicate, LongFunction, Object)
    /// @see #mapIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(long, LongPredicate, LongFunction, Supplier)
    /// @see #mapIfOrThrow(long, LongPredicate, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfOrThrow(
            long value,
            LongPredicate predicate,
            LongFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== POSITIVE ==========
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @see #mapNonNullIfPositive(long, LongFunction)
    /// @see #mapIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositive(long value, LongFunction<? extends @Nullable RESULT> mapper) {
        return value > 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(long, LongFunction)
    /// @see #mapIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfPositive(long value, LongFunction<? extends RESULT> mapper) {
        return value > 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(long, LongFunction)
    /// @see #mapNonNullIfPositive(long, LongFunction)
    /// @see #mapNonNullIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElse(long value, LongFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value > 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfPositive(long, LongFunction)
    /// @see #mapNonNullIfPositive(long, LongFunction)
    /// @see #mapIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElse(long value, LongFunction<? extends RESULT> mapper, RESULT orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(long, LongFunction)
    /// @see #mapNonNullIfPositive(long, LongFunction)
    /// @see #mapIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElseGet(long value, LongFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value > 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfPositive(long, LongFunction)
    /// @see #mapNonNullIfPositive(long, LongFunction)
    /// @see #mapIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElseGet(long value, LongFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not positive.
    ///
    /// @see #mapIfPositive(long, LongFunction)
    /// @see #mapNonNullIfPositive(long, LongFunction)
    /// @see #mapIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfPositiveOrThrow(
            long value,
            LongFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(long, LongFunction)
    /// @see #mapNonNullIfPositive(long, LongFunction)
    /// @see #mapIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfPositiveOrThrow(
            long value,
            LongFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NEGATIVE ==========
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @see #mapNonNullIfNegative(long, LongFunction)
    /// @see #mapIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegative(long value, LongFunction<? extends @Nullable RESULT> mapper) {
        return value < 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(long, LongFunction)
    /// @see #mapIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNegative(long value, LongFunction<? extends RESULT> mapper) {
        return value < 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(long, LongFunction)
    /// @see #mapNonNullIfNegative(long, LongFunction)
    /// @see #mapNonNullIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElse(long value, LongFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value < 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNegative(long, LongFunction)
    /// @see #mapNonNullIfNegative(long, LongFunction)
    /// @see #mapIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElse(long value, LongFunction<? extends RESULT> mapper, RESULT orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(long, LongFunction)
    /// @see #mapNonNullIfNegative(long, LongFunction)
    /// @see #mapIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElseGet(long value, LongFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value < 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNegative(long, LongFunction)
    /// @see #mapNonNullIfNegative(long, LongFunction)
    /// @see #mapIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElseGet(long value, LongFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not negative.
    ///
    /// @see #mapIfNegative(long, LongFunction)
    /// @see #mapNonNullIfNegative(long, LongFunction)
    /// @see #mapIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNegativeOrThrow(
            long value,
            LongFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(long, LongFunction)
    /// @see #mapNonNullIfNegative(long, LongFunction)
    /// @see #mapIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNegativeOrThrow(
            long value,
            LongFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT POSITIVE ==========
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @see #mapNonNullIfNotPositive(long, LongFunction)
    /// @see #mapIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositive(long value, LongFunction<? extends @Nullable RESULT> mapper) {
        return value <= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(long, LongFunction)
    /// @see #mapIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotPositive(long value, LongFunction<? extends RESULT> mapper) {
        return value <= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(long, LongFunction)
    /// @see #mapNonNullIfNotPositive(long, LongFunction)
    /// @see #mapNonNullIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElse(long value, LongFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value <= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotPositive(long, LongFunction)
    /// @see #mapNonNullIfNotPositive(long, LongFunction)
    /// @see #mapIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElse(long value, LongFunction<? extends RESULT> mapper, RESULT orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(long, LongFunction)
    /// @see #mapNonNullIfNotPositive(long, LongFunction)
    /// @see #mapIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElseGet(long value, LongFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value <= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotPositive(long, LongFunction)
    /// @see #mapNonNullIfNotPositive(long, LongFunction)
    /// @see #mapIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElseGet(long value, LongFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is positive.
    ///
    /// @see #mapIfNotPositive(long, LongFunction)
    /// @see #mapNonNullIfNotPositive(long, LongFunction)
    /// @see #mapIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotPositiveOrThrow(
            long value,
            LongFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(long, LongFunction)
    /// @see #mapNonNullIfNotPositive(long, LongFunction)
    /// @see #mapIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(long, LongFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotPositiveOrThrow(
            long value,
            LongFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT NEGATIVE ==========
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @see #mapNonNullIfNotNegative(long, LongFunction)
    /// @see #mapIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegative(long value, LongFunction<? extends @Nullable RESULT> mapper) {
        return value >= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(long, LongFunction)
    /// @see #mapIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotNegative(long value, LongFunction<? extends RESULT> mapper) {
        return value >= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(long, LongFunction)
    /// @see #mapNonNullIfNotNegative(long, LongFunction)
    /// @see #mapNonNullIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElse(long value, LongFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value >= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotNegative(long, LongFunction)
    /// @see #mapNonNullIfNotNegative(long, LongFunction)
    /// @see #mapIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElse(long value, LongFunction<? extends RESULT> mapper, RESULT orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(long, LongFunction)
    /// @see #mapNonNullIfNotNegative(long, LongFunction)
    /// @see #mapIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElseGet(long value, LongFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value >= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotNegative(long, LongFunction)
    /// @see #mapNonNullIfNotNegative(long, LongFunction)
    /// @see #mapIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElseGet(long value, LongFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is negative.
    ///
    /// @see #mapIfNotNegative(long, LongFunction)
    /// @see #mapNonNullIfNotNegative(long, LongFunction)
    /// @see #mapIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotNegativeOrThrow(
            long value,
            LongFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(long, LongFunction)
    /// @see #mapNonNullIfNotNegative(long, LongFunction)
    /// @see #mapIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(long, LongFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotNegativeOrThrow(
            long value,
            LongFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== ZERO ==========
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @see #mapNonNullIfZero(long, LongFunction)
    /// @see #mapIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZero(long value, LongFunction<? extends @Nullable RESULT> mapper) {
        return value == 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(long, LongFunction)
    /// @see #mapIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfZero(long value, LongFunction<? extends RESULT> mapper) {
        return value == 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(long, LongFunction)
    /// @see #mapNonNullIfZero(long, LongFunction)
    /// @see #mapNonNullIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElse(long value, LongFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value == 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfZero(long, LongFunction)
    /// @see #mapNonNullIfZero(long, LongFunction)
    /// @see #mapIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElse(long value, LongFunction<? extends RESULT> mapper, RESULT orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(long, LongFunction)
    /// @see #mapNonNullIfZero(long, LongFunction)
    /// @see #mapIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElseGet(long value, LongFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value == 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfZero(long, LongFunction)
    /// @see #mapNonNullIfZero(long, LongFunction)
    /// @see #mapIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElseGet(long value, LongFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not zero.
    ///
    /// @see #mapIfZero(long, LongFunction)
    /// @see #mapNonNullIfZero(long, LongFunction)
    /// @see #mapIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfZeroOrThrow(
            long value,
            LongFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(long, LongFunction)
    /// @see #mapNonNullIfZero(long, LongFunction)
    /// @see #mapIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfZeroOrThrow(
            long value,
            LongFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT ZERO ==========
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @see #mapNonNullIfNotZero(long, LongFunction)
    /// @see #mapIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZero(long value, LongFunction<? extends @Nullable RESULT> mapper) {
        return value != 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(long, LongFunction)
    /// @see #mapIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotZero(long value, LongFunction<? extends RESULT> mapper) {
        return value != 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(long, LongFunction)
    /// @see #mapNonNullIfNotZero(long, LongFunction)
    /// @see #mapNonNullIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElse(long value, LongFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value != 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotZero(long, LongFunction)
    /// @see #mapNonNullIfNotZero(long, LongFunction)
    /// @see #mapIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElse(long value, LongFunction<? extends RESULT> mapper, RESULT orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(long, LongFunction)
    /// @see #mapNonNullIfNotZero(long, LongFunction)
    /// @see #mapIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElseGet(long value, LongFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value != 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotZero(long, LongFunction)
    /// @see #mapNonNullIfNotZero(long, LongFunction)
    /// @see #mapIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElseGet(long value, LongFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is zero.
    ///
    /// @see #mapIfNotZero(long, LongFunction)
    /// @see #mapNonNullIfNotZero(long, LongFunction)
    /// @see #mapIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotZeroOrThrow(
            long value,
            LongFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(long, LongFunction)
    /// @see #mapNonNullIfNotZero(long, LongFunction)
    /// @see #mapIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(long, LongFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(long, LongFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotZeroOrThrow(
            long value,
            LongFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== IN RANGE ==========
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @see #mapNonNullIfInRange(long, long, long, LongFunction)
    /// @see #mapIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRange(long value, long min, long max, LongFunction<? extends @Nullable RESULT> mapper) {
        return (value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfInRange(long, long, long, LongFunction)
    /// @see #mapIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfInRange(long value, long min, long max, LongFunction<? extends RESULT> mapper) {
        return (value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElse(long value, long min, long max, LongFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfInRange(long, long, long, LongFunction)
    /// @see #mapIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElse(long value, long min, long max, LongFunction<? extends RESULT> mapper, RESULT orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfInRange(long, long, long, LongFunction)
    /// @see #mapIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElseGet(long value, long min, long max, LongFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfInRange(long, long, long, LongFunction)
    /// @see #mapIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElseGet(long value, long min, long max, LongFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is outside the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is outside the given range.
    ///
    /// @see #mapIfInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfInRange(long, long, long, LongFunction)
    /// @see #mapIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfInRangeOrThrow(
            long value,
            long min,
            long max,
            LongFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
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
    /// @see #mapIfInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfInRange(long, long, long, LongFunction)
    /// @see #mapIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfInRangeOrThrow(
            long value,
            long min,
            long max,
            LongFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT IN RANGE ==========
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @see #mapNonNullIfNotInRange(long, long, long, LongFunction)
    /// @see #mapIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRange(long value, long min, long max, LongFunction<? extends @Nullable RESULT> mapper) {
        return !(value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotInRange(long, long, long, LongFunction)
    /// @see #mapIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotInRange(long value, long min, long max, LongFunction<? extends RESULT> mapper) {
        return !(value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfNotInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElse(long value, long min, long max, LongFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfNotInRange(long, long, long, LongFunction)
    /// @see #mapIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElse(long value, long min, long max, LongFunction<? extends RESULT> mapper, RESULT orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfNotInRange(long, long, long, LongFunction)
    /// @see #mapIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElseGet(long value, long min, long max, LongFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `long` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfNotInRange(long, long, long, LongFunction)
    /// @see #mapIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElseGet(long value, long min, long max, LongFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is within the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is within the given range.
    ///
    /// @see #mapIfNotInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfNotInRange(long, long, long, LongFunction)
    /// @see #mapIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotInRangeOrThrow(
            long value,
            long min,
            long max,
            LongFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `long` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `long` value to map.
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
    /// @see #mapIfNotInRange(long, long, long, LongFunction)
    /// @see #mapNonNullIfNotInRange(long, long, long, LongFunction)
    /// @see #mapIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(long, long, long, LongFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(long, long, long, LongFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(long, long, long, LongFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotInRangeOrThrow(
            long value,
            long min,
            long max,
            LongFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
}
