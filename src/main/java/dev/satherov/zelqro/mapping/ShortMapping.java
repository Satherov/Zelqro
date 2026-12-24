package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import dev.satherov.zelqro.function.ShortFunction;
import dev.satherov.zelqro.predicate.ShortPredicate;

import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

///
/// Maps `short` values to new values if a condition on the value holds.
///
@UtilityClass
public class ShortMapping {
    
    // ========== PREDICATE ==========
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `short` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @see #mapNonNullIf(short, ShortPredicate, ShortFunction)
    /// @see #mapIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapNonNullIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIf(short value, ShortPredicate predicate, ShortFunction<? extends @Nullable RESULT> mapper) {
        return predicate.test(value) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `short` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(short, ShortPredicate, ShortFunction)
    /// @see #mapIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapNonNullIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIf(short value, ShortPredicate predicate, ShortFunction<? extends RESULT> mapper) {
        return predicate.test(value) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `short` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(short, ShortPredicate, ShortFunction)
    /// @see #mapNonNullIf(short, ShortPredicate, ShortFunction)
    /// @see #mapNonNullIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElse(short value, ShortPredicate predicate, ShortFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `short` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIf(short, ShortPredicate, ShortFunction)
    /// @see #mapNonNullIf(short, ShortPredicate, ShortFunction)
    /// @see #mapIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElse(short value, ShortPredicate predicate, ShortFunction<? extends RESULT> mapper, RESULT orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `short` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(short, ShortPredicate, ShortFunction)
    /// @see #mapNonNullIf(short, ShortPredicate, ShortFunction)
    /// @see #mapIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapNonNullIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapNonNullIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElseGet(short value, ShortPredicate predicate, ShortFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `short` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIf(short, ShortPredicate, ShortFunction)
    /// @see #mapNonNullIf(short, ShortPredicate, ShortFunction)
    /// @see #mapIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapNonNullIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElseGet(short value, ShortPredicate predicate, ShortFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the predicate returns `false`.
    ///
    /// @see #mapIf(short, ShortPredicate, ShortFunction)
    /// @see #mapNonNullIf(short, ShortPredicate, ShortFunction)
    /// @see #mapIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapNonNullIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfOrThrow(
            short value,
            ShortPredicate predicate,
            ShortFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the predicate returns `false`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(short, ShortPredicate, ShortFunction)
    /// @see #mapNonNullIf(short, ShortPredicate, ShortFunction)
    /// @see #mapIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapNonNullIfOrElse(short, ShortPredicate, ShortFunction, Object)
    /// @see #mapIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(short, ShortPredicate, ShortFunction, Supplier)
    /// @see #mapIfOrThrow(short, ShortPredicate, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfOrThrow(
            short value,
            ShortPredicate predicate,
            ShortFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== POSITIVE ==========
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @see #mapNonNullIfPositive(short, ShortFunction)
    /// @see #mapIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositive(short value, ShortFunction<? extends @Nullable RESULT> mapper) {
        return value > 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(short, ShortFunction)
    /// @see #mapIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfPositive(short value, ShortFunction<? extends RESULT> mapper) {
        return value > 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(short, ShortFunction)
    /// @see #mapNonNullIfPositive(short, ShortFunction)
    /// @see #mapNonNullIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElse(short value, ShortFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value > 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfPositive(short, ShortFunction)
    /// @see #mapNonNullIfPositive(short, ShortFunction)
    /// @see #mapIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElse(short value, ShortFunction<? extends RESULT> mapper, RESULT orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(short, ShortFunction)
    /// @see #mapNonNullIfPositive(short, ShortFunction)
    /// @see #mapIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElseGet(short value, ShortFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value > 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfPositive(short, ShortFunction)
    /// @see #mapNonNullIfPositive(short, ShortFunction)
    /// @see #mapIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElseGet(short value, ShortFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not positive.
    ///
    /// @see #mapIfPositive(short, ShortFunction)
    /// @see #mapNonNullIfPositive(short, ShortFunction)
    /// @see #mapIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfPositiveOrThrow(
            short value,
            ShortFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(short, ShortFunction)
    /// @see #mapNonNullIfPositive(short, ShortFunction)
    /// @see #mapIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfPositiveOrThrow(
            short value,
            ShortFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NEGATIVE ==========
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @see #mapNonNullIfNegative(short, ShortFunction)
    /// @see #mapIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegative(short value, ShortFunction<? extends @Nullable RESULT> mapper) {
        return value < 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(short, ShortFunction)
    /// @see #mapIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNegative(short value, ShortFunction<? extends RESULT> mapper) {
        return value < 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(short, ShortFunction)
    /// @see #mapNonNullIfNegative(short, ShortFunction)
    /// @see #mapNonNullIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElse(short value, ShortFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value < 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNegative(short, ShortFunction)
    /// @see #mapNonNullIfNegative(short, ShortFunction)
    /// @see #mapIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElse(short value, ShortFunction<? extends RESULT> mapper, RESULT orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(short, ShortFunction)
    /// @see #mapNonNullIfNegative(short, ShortFunction)
    /// @see #mapIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElseGet(short value, ShortFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value < 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNegative(short, ShortFunction)
    /// @see #mapNonNullIfNegative(short, ShortFunction)
    /// @see #mapIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElseGet(short value, ShortFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not negative.
    ///
    /// @see #mapIfNegative(short, ShortFunction)
    /// @see #mapNonNullIfNegative(short, ShortFunction)
    /// @see #mapIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNegativeOrThrow(
            short value,
            ShortFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(short, ShortFunction)
    /// @see #mapNonNullIfNegative(short, ShortFunction)
    /// @see #mapIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNegativeOrThrow(
            short value,
            ShortFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT POSITIVE ==========
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @see #mapNonNullIfNotPositive(short, ShortFunction)
    /// @see #mapIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositive(short value, ShortFunction<? extends @Nullable RESULT> mapper) {
        return value <= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(short, ShortFunction)
    /// @see #mapIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotPositive(short value, ShortFunction<? extends RESULT> mapper) {
        return value <= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(short, ShortFunction)
    /// @see #mapNonNullIfNotPositive(short, ShortFunction)
    /// @see #mapNonNullIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElse(short value, ShortFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value <= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotPositive(short, ShortFunction)
    /// @see #mapNonNullIfNotPositive(short, ShortFunction)
    /// @see #mapIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElse(short value, ShortFunction<? extends RESULT> mapper, RESULT orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(short, ShortFunction)
    /// @see #mapNonNullIfNotPositive(short, ShortFunction)
    /// @see #mapIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElseGet(short value, ShortFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value <= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotPositive(short, ShortFunction)
    /// @see #mapNonNullIfNotPositive(short, ShortFunction)
    /// @see #mapIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElseGet(short value, ShortFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is positive.
    ///
    /// @see #mapIfNotPositive(short, ShortFunction)
    /// @see #mapNonNullIfNotPositive(short, ShortFunction)
    /// @see #mapIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotPositiveOrThrow(
            short value,
            ShortFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(short, ShortFunction)
    /// @see #mapNonNullIfNotPositive(short, ShortFunction)
    /// @see #mapIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotPositiveOrThrow(
            short value,
            ShortFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT NEGATIVE ==========
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @see #mapNonNullIfNotNegative(short, ShortFunction)
    /// @see #mapIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegative(short value, ShortFunction<? extends @Nullable RESULT> mapper) {
        return value >= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(short, ShortFunction)
    /// @see #mapIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotNegative(short value, ShortFunction<? extends RESULT> mapper) {
        return value >= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(short, ShortFunction)
    /// @see #mapNonNullIfNotNegative(short, ShortFunction)
    /// @see #mapNonNullIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElse(short value, ShortFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value >= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotNegative(short, ShortFunction)
    /// @see #mapNonNullIfNotNegative(short, ShortFunction)
    /// @see #mapIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElse(short value, ShortFunction<? extends RESULT> mapper, RESULT orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(short, ShortFunction)
    /// @see #mapNonNullIfNotNegative(short, ShortFunction)
    /// @see #mapIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElseGet(short value, ShortFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value >= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotNegative(short, ShortFunction)
    /// @see #mapNonNullIfNotNegative(short, ShortFunction)
    /// @see #mapIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElseGet(short value, ShortFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is negative.
    ///
    /// @see #mapIfNotNegative(short, ShortFunction)
    /// @see #mapNonNullIfNotNegative(short, ShortFunction)
    /// @see #mapIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotNegativeOrThrow(
            short value,
            ShortFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(short, ShortFunction)
    /// @see #mapNonNullIfNotNegative(short, ShortFunction)
    /// @see #mapIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotNegativeOrThrow(
            short value,
            ShortFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== ZERO ==========
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @see #mapNonNullIfZero(short, ShortFunction)
    /// @see #mapIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZero(short value, ShortFunction<? extends @Nullable RESULT> mapper) {
        return value == 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(short, ShortFunction)
    /// @see #mapIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfZero(short value, ShortFunction<? extends RESULT> mapper) {
        return value == 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(short, ShortFunction)
    /// @see #mapNonNullIfZero(short, ShortFunction)
    /// @see #mapNonNullIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElse(short value, ShortFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value == 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfZero(short, ShortFunction)
    /// @see #mapNonNullIfZero(short, ShortFunction)
    /// @see #mapIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElse(short value, ShortFunction<? extends RESULT> mapper, RESULT orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(short, ShortFunction)
    /// @see #mapNonNullIfZero(short, ShortFunction)
    /// @see #mapIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElseGet(short value, ShortFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value == 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfZero(short, ShortFunction)
    /// @see #mapNonNullIfZero(short, ShortFunction)
    /// @see #mapIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElseGet(short value, ShortFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not zero.
    ///
    /// @see #mapIfZero(short, ShortFunction)
    /// @see #mapNonNullIfZero(short, ShortFunction)
    /// @see #mapIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfZeroOrThrow(
            short value,
            ShortFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(short, ShortFunction)
    /// @see #mapNonNullIfZero(short, ShortFunction)
    /// @see #mapIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfZeroOrThrow(
            short value,
            ShortFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT ZERO ==========
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @see #mapNonNullIfNotZero(short, ShortFunction)
    /// @see #mapIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZero(short value, ShortFunction<? extends @Nullable RESULT> mapper) {
        return value != 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(short, ShortFunction)
    /// @see #mapIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotZero(short value, ShortFunction<? extends RESULT> mapper) {
        return value != 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(short, ShortFunction)
    /// @see #mapNonNullIfNotZero(short, ShortFunction)
    /// @see #mapNonNullIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElse(short value, ShortFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value != 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotZero(short, ShortFunction)
    /// @see #mapNonNullIfNotZero(short, ShortFunction)
    /// @see #mapIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElse(short value, ShortFunction<? extends RESULT> mapper, RESULT orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(short, ShortFunction)
    /// @see #mapNonNullIfNotZero(short, ShortFunction)
    /// @see #mapIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElseGet(short value, ShortFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value != 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotZero(short, ShortFunction)
    /// @see #mapNonNullIfNotZero(short, ShortFunction)
    /// @see #mapIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElseGet(short value, ShortFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is zero.
    ///
    /// @see #mapIfNotZero(short, ShortFunction)
    /// @see #mapNonNullIfNotZero(short, ShortFunction)
    /// @see #mapIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotZeroOrThrow(
            short value,
            ShortFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(short, ShortFunction)
    /// @see #mapNonNullIfNotZero(short, ShortFunction)
    /// @see #mapIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(short, ShortFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(short, ShortFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotZeroOrThrow(
            short value,
            ShortFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== IN RANGE ==========
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @see #mapNonNullIfInRange(short, short, short, ShortFunction)
    /// @see #mapIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRange(short value, short min, short max, ShortFunction<? extends @Nullable RESULT> mapper) {
        return (value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfInRange(short, short, short, ShortFunction)
    /// @see #mapIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfInRange(short value, short min, short max, ShortFunction<? extends RESULT> mapper) {
        return (value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElse(short value, short min, short max, ShortFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfInRange(short, short, short, ShortFunction)
    /// @see #mapIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElse(short value, short min, short max, ShortFunction<? extends RESULT> mapper, RESULT orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfInRange(short, short, short, ShortFunction)
    /// @see #mapIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElseGet(short value, short min, short max, ShortFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfInRange(short, short, short, ShortFunction)
    /// @see #mapIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElseGet(short value, short min, short max, ShortFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is outside the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is outside the given range.
    ///
    /// @see #mapIfInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfInRange(short, short, short, ShortFunction)
    /// @see #mapIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfInRangeOrThrow(
            short value,
            short min,
            short max,
            ShortFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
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
    /// @see #mapIfInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfInRange(short, short, short, ShortFunction)
    /// @see #mapIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfInRangeOrThrow(
            short value,
            short min,
            short max,
            ShortFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT IN RANGE ==========
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @see #mapNonNullIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRange(short value, short min, short max, ShortFunction<? extends @Nullable RESULT> mapper) {
        return !(value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotInRange(short value, short min, short max, ShortFunction<? extends RESULT> mapper) {
        return !(value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElse(short value, short min, short max, ShortFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElse(short value, short min, short max, ShortFunction<? extends RESULT> mapper, RESULT orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElseGet(short value, short min, short max, ShortFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `short` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElseGet(short value, short min, short max, ShortFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is within the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is within the given range.
    ///
    /// @see #mapIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotInRangeOrThrow(
            short value,
            short min,
            short max,
            ShortFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `short` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `short` value to map.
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
    /// @see #mapIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapNonNullIfNotInRange(short, short, short, ShortFunction)
    /// @see #mapIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(short, short, short, ShortFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(short, short, short, ShortFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(short, short, short, ShortFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotInRangeOrThrow(
            short value,
            short min,
            short max,
            ShortFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
}
