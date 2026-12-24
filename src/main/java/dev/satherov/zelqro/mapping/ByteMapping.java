package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import dev.satherov.zelqro.function.ByteFunction;
import dev.satherov.zelqro.predicate.BytePredicate;

import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

///
/// Maps `byte` values to new values if a condition on the value holds.
///
@UtilityClass
public class ByteMapping {
    
    // ========== PREDICATE ==========
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `byte` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @see #mapNonNullIf(byte, BytePredicate, ByteFunction)
    /// @see #mapIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapNonNullIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIf(byte value, BytePredicate predicate, ByteFunction<? extends @Nullable RESULT> mapper) {
        return predicate.test(value) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `byte` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(byte, BytePredicate, ByteFunction)
    /// @see #mapIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapNonNullIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIf(byte value, BytePredicate predicate, ByteFunction<? extends RESULT> mapper) {
        return predicate.test(value) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(byte, BytePredicate, ByteFunction)
    /// @see #mapNonNullIf(byte, BytePredicate, ByteFunction)
    /// @see #mapNonNullIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElse(byte value, BytePredicate predicate, ByteFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIf(byte, BytePredicate, ByteFunction)
    /// @see #mapNonNullIf(byte, BytePredicate, ByteFunction)
    /// @see #mapIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElse(byte value, BytePredicate predicate, ByteFunction<? extends RESULT> mapper, RESULT orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(byte, BytePredicate, ByteFunction)
    /// @see #mapNonNullIf(byte, BytePredicate, ByteFunction)
    /// @see #mapIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapNonNullIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapNonNullIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElseGet(byte value, BytePredicate predicate, ByteFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIf(byte, BytePredicate, ByteFunction)
    /// @see #mapNonNullIf(byte, BytePredicate, ByteFunction)
    /// @see #mapIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapNonNullIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElseGet(byte value, BytePredicate predicate, ByteFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the predicate returns `false`.
    ///
    /// @see #mapIf(byte, BytePredicate, ByteFunction)
    /// @see #mapNonNullIf(byte, BytePredicate, ByteFunction)
    /// @see #mapIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapNonNullIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfOrThrow(
            byte value,
            BytePredicate predicate,
            ByteFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the predicate returns `false`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(byte, BytePredicate, ByteFunction)
    /// @see #mapNonNullIf(byte, BytePredicate, ByteFunction)
    /// @see #mapIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapNonNullIfOrElse(byte, BytePredicate, ByteFunction, Object)
    /// @see #mapIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(byte, BytePredicate, ByteFunction, Supplier)
    /// @see #mapIfOrThrow(byte, BytePredicate, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfOrThrow(
            byte value,
            BytePredicate predicate,
            ByteFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (predicate.test(value)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== POSITIVE ==========
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @see #mapNonNullIfPositive(byte, ByteFunction)
    /// @see #mapIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositive(byte value, ByteFunction<? extends @Nullable RESULT> mapper) {
        return value > 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is positive.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(byte, ByteFunction)
    /// @see #mapIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfPositive(byte value, ByteFunction<? extends RESULT> mapper) {
        return value > 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(byte, ByteFunction)
    /// @see #mapNonNullIfPositive(byte, ByteFunction)
    /// @see #mapNonNullIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElse(byte value, ByteFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value > 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not positive.
    ///
    /// @return The mapped value, or `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfPositive(byte, ByteFunction)
    /// @see #mapNonNullIfPositive(byte, ByteFunction)
    /// @see #mapIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElse(byte value, ByteFunction<? extends RESULT> mapper, RESULT orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @see #mapIfPositive(byte, ByteFunction)
    /// @see #mapNonNullIfPositive(byte, ByteFunction)
    /// @see #mapIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfPositiveOrElseGet(byte value, ByteFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value > 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfPositive(byte, ByteFunction)
    /// @see #mapNonNullIfPositive(byte, ByteFunction)
    /// @see #mapIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfPositiveOrElseGet(byte value, ByteFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value > 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not positive.
    ///
    /// @see #mapIfPositive(byte, ByteFunction)
    /// @see #mapNonNullIfPositive(byte, ByteFunction)
    /// @see #mapIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfPositiveOrThrow(
            byte value,
            ByteFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is positive.
    ///
    /// If the value is not positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfPositive(byte, ByteFunction)
    /// @see #mapNonNullIfPositive(byte, ByteFunction)
    /// @see #mapIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfPositiveOrThrow(
            byte value,
            ByteFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value > 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NEGATIVE ==========
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @see #mapNonNullIfNegative(byte, ByteFunction)
    /// @see #mapIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegative(byte value, ByteFunction<? extends @Nullable RESULT> mapper) {
        return value < 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is negative.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(byte, ByteFunction)
    /// @see #mapIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNegative(byte value, ByteFunction<? extends RESULT> mapper) {
        return value < 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElse(byte value, ByteFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value < 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not negative.
    ///
    /// @return The mapped value, or `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNegative(byte, ByteFunction)
    /// @see #mapIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElse(byte value, ByteFunction<? extends RESULT> mapper, RESULT orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @see #mapIfNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNegative(byte, ByteFunction)
    /// @see #mapIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNegativeOrElseGet(byte value, ByteFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value < 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNegative(byte, ByteFunction)
    /// @see #mapIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNegativeOrElseGet(byte value, ByteFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value < 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not negative.
    ///
    /// @see #mapIfNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNegative(byte, ByteFunction)
    /// @see #mapIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNegativeOrThrow(
            byte value,
            ByteFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is negative.
    ///
    /// If the value is not negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNegative(byte, ByteFunction)
    /// @see #mapIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNegativeOrThrow(
            byte value,
            ByteFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT POSITIVE ==========
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @see #mapNonNullIfNotPositive(byte, ByteFunction)
    /// @see #mapIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositive(byte value, ByteFunction<? extends @Nullable RESULT> mapper) {
        return value <= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not positive.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(byte, ByteFunction)
    /// @see #mapIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotPositive(byte value, ByteFunction<? extends RESULT> mapper) {
        return value <= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(byte, ByteFunction)
    /// @see #mapNonNullIfNotPositive(byte, ByteFunction)
    /// @see #mapNonNullIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElse(byte value, ByteFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value <= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is positive.
    ///
    /// @return The mapped value, or `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotPositive(byte, ByteFunction)
    /// @see #mapNonNullIfNotPositive(byte, ByteFunction)
    /// @see #mapIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElse(byte value, ByteFunction<? extends RESULT> mapper, RESULT orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @see #mapIfNotPositive(byte, ByteFunction)
    /// @see #mapNonNullIfNotPositive(byte, ByteFunction)
    /// @see #mapIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotPositiveOrElseGet(byte value, ByteFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value <= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is positive.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is positive.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotPositive(byte, ByteFunction)
    /// @see #mapNonNullIfNotPositive(byte, ByteFunction)
    /// @see #mapIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotPositiveOrElseGet(byte value, ByteFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value <= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is positive.
    ///
    /// @see #mapIfNotPositive(byte, ByteFunction)
    /// @see #mapNonNullIfNotPositive(byte, ByteFunction)
    /// @see #mapIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotPositiveOrThrow(
            byte value,
            ByteFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not positive.
    ///
    /// If the value is positive, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is positive.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is positive.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotPositive(byte, ByteFunction)
    /// @see #mapNonNullIfNotPositive(byte, ByteFunction)
    /// @see #mapIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotPositiveOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotPositiveOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotPositiveOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotPositiveOrThrow(
            byte value,
            ByteFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value <= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT NEGATIVE ==========
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @see #mapNonNullIfNotNegative(byte, ByteFunction)
    /// @see #mapIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegative(byte value, ByteFunction<? extends @Nullable RESULT> mapper) {
        return value >= 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not negative.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(byte, ByteFunction)
    /// @see #mapIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotNegative(byte value, ByteFunction<? extends RESULT> mapper) {
        return value >= 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNotNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElse(byte value, ByteFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value >= 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is negative.
    ///
    /// @return The mapped value, or `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNotNegative(byte, ByteFunction)
    /// @see #mapIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElse(byte value, ByteFunction<? extends RESULT> mapper, RESULT orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @see #mapIfNotNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNotNegative(byte, ByteFunction)
    /// @see #mapIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotNegativeOrElseGet(byte value, ByteFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value >= 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is negative.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is negative.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNotNegative(byte, ByteFunction)
    /// @see #mapIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotNegativeOrElseGet(byte value, ByteFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value >= 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is negative.
    ///
    /// @see #mapIfNotNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNotNegative(byte, ByteFunction)
    /// @see #mapIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotNegativeOrThrow(
            byte value,
            ByteFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not negative.
    ///
    /// If the value is negative, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is negative.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is negative.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotNegative(byte, ByteFunction)
    /// @see #mapNonNullIfNotNegative(byte, ByteFunction)
    /// @see #mapIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotNegativeOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotNegativeOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotNegativeOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotNegativeOrThrow(
            byte value,
            ByteFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== ZERO ==========
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @see #mapNonNullIfZero(byte, ByteFunction)
    /// @see #mapIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZero(byte value, ByteFunction<? extends @Nullable RESULT> mapper) {
        return value == 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(byte, ByteFunction)
    /// @see #mapIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfZero(byte value, ByteFunction<? extends RESULT> mapper) {
        return value == 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(byte, ByteFunction)
    /// @see #mapNonNullIfZero(byte, ByteFunction)
    /// @see #mapNonNullIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElse(byte value, ByteFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value == 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfZero(byte, ByteFunction)
    /// @see #mapNonNullIfZero(byte, ByteFunction)
    /// @see #mapIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElse(byte value, ByteFunction<? extends RESULT> mapper, RESULT orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(byte, ByteFunction)
    /// @see #mapNonNullIfZero(byte, ByteFunction)
    /// @see #mapIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElseGet(byte value, ByteFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value == 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfZero(byte, ByteFunction)
    /// @see #mapNonNullIfZero(byte, ByteFunction)
    /// @see #mapIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElseGet(byte value, ByteFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not zero.
    ///
    /// @see #mapIfZero(byte, ByteFunction)
    /// @see #mapNonNullIfZero(byte, ByteFunction)
    /// @see #mapIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfZeroOrThrow(
            byte value,
            ByteFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(byte, ByteFunction)
    /// @see #mapNonNullIfZero(byte, ByteFunction)
    /// @see #mapIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfZeroOrThrow(
            byte value,
            ByteFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT ZERO ==========
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @see #mapNonNullIfNotZero(byte, ByteFunction)
    /// @see #mapIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZero(byte value, ByteFunction<? extends @Nullable RESULT> mapper) {
        return value != 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(byte, ByteFunction)
    /// @see #mapIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotZero(byte value, ByteFunction<? extends RESULT> mapper) {
        return value != 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(byte, ByteFunction)
    /// @see #mapNonNullIfNotZero(byte, ByteFunction)
    /// @see #mapNonNullIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElse(byte value, ByteFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value != 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotZero(byte, ByteFunction)
    /// @see #mapNonNullIfNotZero(byte, ByteFunction)
    /// @see #mapIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElse(byte value, ByteFunction<? extends RESULT> mapper, RESULT orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(byte, ByteFunction)
    /// @see #mapNonNullIfNotZero(byte, ByteFunction)
    /// @see #mapIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElseGet(byte value, ByteFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value != 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotZero(byte, ByteFunction)
    /// @see #mapNonNullIfNotZero(byte, ByteFunction)
    /// @see #mapIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElseGet(byte value, ByteFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is zero.
    ///
    /// @see #mapIfNotZero(byte, ByteFunction)
    /// @see #mapNonNullIfNotZero(byte, ByteFunction)
    /// @see #mapIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotZeroOrThrow(
            byte value,
            ByteFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(byte, ByteFunction)
    /// @see #mapNonNullIfNotZero(byte, ByteFunction)
    /// @see #mapIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(byte, ByteFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(byte, ByteFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotZeroOrThrow(
            byte value,
            ByteFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== IN RANGE ==========
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @see #mapNonNullIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRange(byte value, byte min, byte max, ByteFunction<? extends @Nullable RESULT> mapper) {
        return (value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfInRange(byte value, byte min, byte max, ByteFunction<? extends RESULT> mapper) {
        return (value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElse(byte value, byte min, byte max, ByteFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElse(byte value, byte min, byte max, ByteFunction<? extends RESULT> mapper, RESULT orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElseGet(byte value, byte min, byte max, ByteFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElseGet(byte value, byte min, byte max, ByteFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is outside the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is outside the given range.
    ///
    /// @see #mapIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfInRangeOrThrow(
            byte value,
            byte min,
            byte max,
            ByteFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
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
    /// @see #mapIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfInRangeOrThrow(
            byte value,
            byte min,
            byte max,
            ByteFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== NOT IN RANGE ==========
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @see #mapNonNullIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRange(byte value, byte min, byte max, ByteFunction<? extends @Nullable RESULT> mapper) {
        return !(value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotInRange(byte value, byte min, byte max, ByteFunction<? extends RESULT> mapper) {
        return !(value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElse(byte value, byte min, byte max, ByteFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElse(byte value, byte min, byte max, ByteFunction<? extends RESULT> mapper, RESULT orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElseGet(byte value, byte min, byte max, ByteFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `byte` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElseGet(byte value, byte min, byte max, ByteFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is within the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is within the given range.
    ///
    /// @see #mapIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotInRangeOrThrow(
            byte value,
            byte min,
            byte max,
            ByteFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given `byte` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `byte` value to map.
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
    /// @see #mapIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapNonNullIfNotInRange(byte, byte, byte, ByteFunction)
    /// @see #mapIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(byte, byte, byte, ByteFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(byte, byte, byte, ByteFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(byte, byte, byte, ByteFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotInRangeOrThrow(
            byte value,
            byte min,
            byte max,
            ByteFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!(value >= min && value <= max)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
}
