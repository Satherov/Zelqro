package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.DoubleFunction;
import java.util.function.DoublePredicate;
import java.util.function.Supplier;

///
/// Maps `double` values to new values if a condition on the value holds.
///
/// A `NaN` value fails every sign, zero, and range condition except not zero and not in range.
///
/// Both `0.0D` and `-0.0D` count as zero.
///
@UtilityClass
public class DoubleMapping {
    
    // ========== PREDICATE ==========
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `double` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @see #mapNonNullIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapNonNullIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIf(double value, DoublePredicate predicate, DoubleFunction<? extends @Nullable RESULT> mapper) {
        return predicate.test(value) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `double` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapNonNullIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIf(double value, DoublePredicate predicate, DoubleFunction<? extends RESULT> mapper) {
        return predicate.test(value) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `double` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapNonNullIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapNonNullIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElse(double value, DoublePredicate predicate, DoubleFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `double` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapNonNullIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElse(double value, DoublePredicate predicate, DoubleFunction<? extends RESULT> mapper, RESULT orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `double` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapNonNullIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapNonNullIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapNonNullIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElseGet(double value, DoublePredicate predicate, DoubleFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `double` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapNonNullIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapNonNullIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElseGet(double value, DoublePredicate predicate, DoubleFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the predicate returns `false`.
    ///
    /// @see #mapIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapNonNullIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapNonNullIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfOrThrow(
            double value,
            DoublePredicate predicate,
            DoubleFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the predicate returns `false`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapNonNullIf(double, DoublePredicate, DoubleFunction)
    /// @see #mapIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapNonNullIfOrElse(double, DoublePredicate, DoubleFunction, Object)
    /// @see #mapIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(double, DoublePredicate, DoubleFunction, Supplier)
    /// @see #mapIfOrThrow(double, DoublePredicate, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfOrThrow(
            double value,
            DoublePredicate predicate,
            DoubleFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== POSITIVE ==========
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @see #mapNonNullIfPositive(double, DoubleFunction)
    /// @see #mapIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositive(double value, DoubleFunction<? extends @Nullable RESULT> mapper) {
        return value > 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(double, DoubleFunction)
    /// @see #mapIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfPositive(double value, DoubleFunction<? extends RESULT> mapper) {
        return value > 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(double, DoubleFunction)
    /// @see #mapNonNullIfPositive(double, DoubleFunction)
    /// @see #mapNonNullIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElse(double value, DoubleFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value > 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfPositive(double, DoubleFunction)
    /// @see #mapNonNullIfPositive(double, DoubleFunction)
    /// @see #mapIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElse(double value, DoubleFunction<? extends RESULT> mapper, RESULT orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(double, DoubleFunction)
    /// @see #mapNonNullIfPositive(double, DoubleFunction)
    /// @see #mapIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElseGet(double value, DoubleFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value > 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfPositive(double, DoubleFunction)
    /// @see #mapNonNullIfPositive(double, DoubleFunction)
    /// @see #mapIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElseGet(double value, DoubleFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not positive.
    ///
    /// @see #mapIfPositive(double, DoubleFunction)
    /// @see #mapNonNullIfPositive(double, DoubleFunction)
    /// @see #mapIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfPositiveOrThrow(
            double value,
            DoubleFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(double, DoubleFunction)
    /// @see #mapNonNullIfPositive(double, DoubleFunction)
    /// @see #mapIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfPositiveOrThrow(
            double value,
            DoubleFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NEGATIVE ==========
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @see #mapNonNullIfNegative(double, DoubleFunction)
    /// @see #mapIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegative(double value, DoubleFunction<? extends @Nullable RESULT> mapper) {
        return value < 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(double, DoubleFunction)
    /// @see #mapIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNegative(double value, DoubleFunction<? extends RESULT> mapper) {
        return value < 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElse(double value, DoubleFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value < 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNegative(double, DoubleFunction)
    /// @see #mapIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElse(double value, DoubleFunction<? extends RESULT> mapper, RESULT orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNegative(double, DoubleFunction)
    /// @see #mapIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElseGet(double value, DoubleFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value < 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNegative(double, DoubleFunction)
    /// @see #mapIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElseGet(double value, DoubleFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not negative.
    ///
    /// @see #mapIfNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNegative(double, DoubleFunction)
    /// @see #mapIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNegativeOrThrow(
            double value,
            DoubleFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNegative(double, DoubleFunction)
    /// @see #mapIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNegativeOrThrow(
            double value,
            DoubleFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT POSITIVE ==========
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @see #mapNonNullIfNotPositive(double, DoubleFunction)
    /// @see #mapIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositive(double value, DoubleFunction<? extends @Nullable RESULT> mapper) {
        return value <= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(double, DoubleFunction)
    /// @see #mapIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotPositive(double value, DoubleFunction<? extends RESULT> mapper) {
        return value <= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(double, DoubleFunction)
    /// @see #mapNonNullIfNotPositive(double, DoubleFunction)
    /// @see #mapNonNullIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElse(double value, DoubleFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value <= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotPositive(double, DoubleFunction)
    /// @see #mapNonNullIfNotPositive(double, DoubleFunction)
    /// @see #mapIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElse(double value, DoubleFunction<? extends RESULT> mapper, RESULT orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(double, DoubleFunction)
    /// @see #mapNonNullIfNotPositive(double, DoubleFunction)
    /// @see #mapIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElseGet(double value, DoubleFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value <= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotPositive(double, DoubleFunction)
    /// @see #mapNonNullIfNotPositive(double, DoubleFunction)
    /// @see #mapIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElseGet(double value, DoubleFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is positive.
    ///
    /// @see #mapIfNotPositive(double, DoubleFunction)
    /// @see #mapNonNullIfNotPositive(double, DoubleFunction)
    /// @see #mapIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotPositiveOrThrow(
            double value,
            DoubleFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(double, DoubleFunction)
    /// @see #mapNonNullIfNotPositive(double, DoubleFunction)
    /// @see #mapIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotPositiveOrThrow(
            double value,
            DoubleFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT NEGATIVE ==========
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @see #mapNonNullIfNotNegative(double, DoubleFunction)
    /// @see #mapIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegative(double value, DoubleFunction<? extends @Nullable RESULT> mapper) {
        return value >= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(double, DoubleFunction)
    /// @see #mapIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotNegative(double value, DoubleFunction<? extends RESULT> mapper) {
        return value >= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNotNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElse(double value, DoubleFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value >= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNotNegative(double, DoubleFunction)
    /// @see #mapIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElse(double value, DoubleFunction<? extends RESULT> mapper, RESULT orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNotNegative(double, DoubleFunction)
    /// @see #mapIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElseGet(double value, DoubleFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value >= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNotNegative(double, DoubleFunction)
    /// @see #mapIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElseGet(double value, DoubleFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is negative.
    ///
    /// @see #mapIfNotNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNotNegative(double, DoubleFunction)
    /// @see #mapIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotNegativeOrThrow(
            double value,
            DoubleFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(double, DoubleFunction)
    /// @see #mapNonNullIfNotNegative(double, DoubleFunction)
    /// @see #mapIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotNegativeOrThrow(
            double value,
            DoubleFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== ZERO ==========
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @see #mapNonNullIfZero(double, DoubleFunction)
    /// @see #mapIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZero(double value, DoubleFunction<? extends @Nullable RESULT> mapper) {
        return value == 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(double, DoubleFunction)
    /// @see #mapIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfZero(double value, DoubleFunction<? extends RESULT> mapper) {
        return value == 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(double, DoubleFunction)
    /// @see #mapNonNullIfZero(double, DoubleFunction)
    /// @see #mapNonNullIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElse(double value, DoubleFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value == 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfZero(double, DoubleFunction)
    /// @see #mapNonNullIfZero(double, DoubleFunction)
    /// @see #mapIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElse(double value, DoubleFunction<? extends RESULT> mapper, RESULT orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(double, DoubleFunction)
    /// @see #mapNonNullIfZero(double, DoubleFunction)
    /// @see #mapIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElseGet(double value, DoubleFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value == 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfZero(double, DoubleFunction)
    /// @see #mapNonNullIfZero(double, DoubleFunction)
    /// @see #mapIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElseGet(double value, DoubleFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not zero.
    ///
    /// @see #mapIfZero(double, DoubleFunction)
    /// @see #mapNonNullIfZero(double, DoubleFunction)
    /// @see #mapIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfZeroOrThrow(
            double value,
            DoubleFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(double, DoubleFunction)
    /// @see #mapNonNullIfZero(double, DoubleFunction)
    /// @see #mapIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfZeroOrThrow(
            double value,
            DoubleFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT ZERO ==========
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @see #mapNonNullIfNotZero(double, DoubleFunction)
    /// @see #mapIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZero(double value, DoubleFunction<? extends @Nullable RESULT> mapper) {
        return value != 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(double, DoubleFunction)
    /// @see #mapIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotZero(double value, DoubleFunction<? extends RESULT> mapper) {
        return value != 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(double, DoubleFunction)
    /// @see #mapNonNullIfNotZero(double, DoubleFunction)
    /// @see #mapNonNullIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElse(double value, DoubleFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value != 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotZero(double, DoubleFunction)
    /// @see #mapNonNullIfNotZero(double, DoubleFunction)
    /// @see #mapIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElse(double value, DoubleFunction<? extends RESULT> mapper, RESULT orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(double, DoubleFunction)
    /// @see #mapNonNullIfNotZero(double, DoubleFunction)
    /// @see #mapIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElseGet(double value, DoubleFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value != 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotZero(double, DoubleFunction)
    /// @see #mapNonNullIfNotZero(double, DoubleFunction)
    /// @see #mapIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElseGet(double value, DoubleFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is zero.
    ///
    /// @see #mapIfNotZero(double, DoubleFunction)
    /// @see #mapNonNullIfNotZero(double, DoubleFunction)
    /// @see #mapIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotZeroOrThrow(
            double value,
            DoubleFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(double, DoubleFunction)
    /// @see #mapNonNullIfNotZero(double, DoubleFunction)
    /// @see #mapIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(double, DoubleFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(double, DoubleFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotZeroOrThrow(
            double value,
            DoubleFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== IN RANGE ==========
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @see #mapNonNullIfInRange(double, double, double, DoubleFunction)
    /// @see #mapIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRange(double value, double min, double max, DoubleFunction<? extends @Nullable RESULT> mapper) {
        return (value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfInRange(double, double, double, DoubleFunction)
    /// @see #mapIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfInRange(double value, double min, double max, DoubleFunction<? extends RESULT> mapper) {
        return (value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElse(double value, double min, double max, DoubleFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfInRange(double, double, double, DoubleFunction)
    /// @see #mapIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElse(double value, double min, double max, DoubleFunction<? extends RESULT> mapper, RESULT orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfInRange(double, double, double, DoubleFunction)
    /// @see #mapIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElseGet(double value, double min, double max, DoubleFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfInRange(double, double, double, DoubleFunction)
    /// @see #mapIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElseGet(double value, double min, double max, DoubleFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is outside the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is outside the given range.
    ///
    /// @see #mapIfInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfInRange(double, double, double, DoubleFunction)
    /// @see #mapIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfInRangeOrThrow(
            double value,
            double min,
            double max,
            DoubleFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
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
    /// @see #mapIfInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfInRange(double, double, double, DoubleFunction)
    /// @see #mapIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfInRangeOrThrow(
            double value,
            double min,
            double max,
            DoubleFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT IN RANGE ==========
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @see #mapNonNullIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRange(double value, double min, double max, DoubleFunction<? extends @Nullable RESULT> mapper) {
        return !(value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotInRange(double value, double min, double max, DoubleFunction<? extends RESULT> mapper) {
        return !(value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElse(double value, double min, double max, DoubleFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElse(double value, double min, double max, DoubleFunction<? extends RESULT> mapper, RESULT orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElseGet(double value, double min, double max, DoubleFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `double` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElseGet(double value, double min, double max, DoubleFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is within the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is within the given range.
    ///
    /// @see #mapIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotInRangeOrThrow(
            double value,
            double min,
            double max,
            DoubleFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `double` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `double` value to map.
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
    /// @see #mapIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapNonNullIfNotInRange(double, double, double, DoubleFunction)
    /// @see #mapIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(double, double, double, DoubleFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(double, double, double, DoubleFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(double, double, double, DoubleFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotInRangeOrThrow(
            double value,
            double min,
            double max,
            DoubleFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
}
