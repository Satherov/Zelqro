package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import dev.satherov.zelqro.function.CharFunction;
import dev.satherov.zelqro.predicate.CharPredicate;

import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

///
/// Maps `char` values to new values if a condition on the value holds.
///
/// `char` is unsigned, so it has no positive or negative conditions.
///
/// A zero `char` is the null character, `U+0000`.
///
@UtilityClass
public class CharMapping {
    
    // ========== PREDICATE ==========
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `char` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @see #mapNonNullIf(char, CharPredicate, CharFunction)
    /// @see #mapIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapNonNullIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIf(char value, CharPredicate predicate, CharFunction<? extends @Nullable RESULT> mapper) {
        return predicate.test(value) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// @param value     The `char` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(char, CharPredicate, CharFunction)
    /// @see #mapIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapNonNullIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIf(char value, CharPredicate predicate, CharFunction<? extends RESULT> mapper) {
        return predicate.test(value) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `char` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(char, CharPredicate, CharFunction)
    /// @see #mapNonNullIf(char, CharPredicate, CharFunction)
    /// @see #mapNonNullIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElse(char value, CharPredicate predicate, CharFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The `char` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIf(char, CharPredicate, CharFunction)
    /// @see #mapNonNullIf(char, CharPredicate, CharFunction)
    /// @see #mapIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElse(char value, CharPredicate predicate, CharFunction<? extends RESULT> mapper, RESULT orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `char` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @see #mapIf(char, CharPredicate, CharFunction)
    /// @see #mapNonNullIf(char, CharPredicate, CharFunction)
    /// @see #mapIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapNonNullIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapNonNullIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfOrElseGet(char value, CharPredicate predicate, CharFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return predicate.test(value) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The `char` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIf(char, CharPredicate, CharFunction)
    /// @see #mapNonNullIf(char, CharPredicate, CharFunction)
    /// @see #mapIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapNonNullIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfOrElseGet(char value, CharPredicate predicate, CharFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return predicate.test(value) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `char` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the predicate returns `false`.
    ///
    /// @see #mapIf(char, CharPredicate, CharFunction)
    /// @see #mapNonNullIf(char, CharPredicate, CharFunction)
    /// @see #mapIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapNonNullIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfOrThrow(
            char value,
            CharPredicate predicate,
            CharFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!predicate.test(value)) {
            throw exception.get();
        }
        
        return mapper.apply(value);
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the predicate returns `true`.
    ///
    /// If the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `char` value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the predicate returns `false`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(char, CharPredicate, CharFunction)
    /// @see #mapNonNullIf(char, CharPredicate, CharFunction)
    /// @see #mapIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapNonNullIfOrElse(char, CharPredicate, CharFunction, Object)
    /// @see #mapIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapNonNullIfOrElseGet(char, CharPredicate, CharFunction, Supplier)
    /// @see #mapIfOrThrow(char, CharPredicate, CharFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfOrThrow(
            char value,
            CharPredicate predicate,
            CharFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!predicate.test(value)) {
            throw exception.get();
        }
        
        return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
    }
    
    // ========== ZERO ==========
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @see #mapNonNullIfZero(char, CharFunction)
    /// @see #mapIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZero(char value, CharFunction<? extends @Nullable RESULT> mapper) {
        return value == 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is zero.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(char, CharFunction)
    /// @see #mapIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfZero(char value, CharFunction<? extends RESULT> mapper) {
        return value == 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(char, CharFunction)
    /// @see #mapNonNullIfZero(char, CharFunction)
    /// @see #mapNonNullIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElse(char value, CharFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value == 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not zero.
    ///
    /// @return The mapped value, or `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfZero(char, CharFunction)
    /// @see #mapNonNullIfZero(char, CharFunction)
    /// @see #mapIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElse(char value, CharFunction<? extends RESULT> mapper, RESULT orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @see #mapIfZero(char, CharFunction)
    /// @see #mapNonNullIfZero(char, CharFunction)
    /// @see #mapIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfZeroOrElseGet(char value, CharFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value == 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfZero(char, CharFunction)
    /// @see #mapNonNullIfZero(char, CharFunction)
    /// @see #mapIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfZeroOrElseGet(char value, CharFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value == 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `char` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not zero.
    ///
    /// @see #mapIfZero(char, CharFunction)
    /// @see #mapNonNullIfZero(char, CharFunction)
    /// @see #mapIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfZeroOrThrow(
            char value,
            CharFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            throw exception.get();
        }
        
        return mapper.apply(value);
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is zero.
    ///
    /// If the value is not zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `char` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfZero(char, CharFunction)
    /// @see #mapNonNullIfZero(char, CharFunction)
    /// @see #mapIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfZeroOrThrow(
            char value,
            CharFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != 0) {
            throw exception.get();
        }
        
        return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
    }
    
    // ========== NOT ZERO ==========
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @see #mapNonNullIfNotZero(char, CharFunction)
    /// @see #mapIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZero(char value, CharFunction<? extends @Nullable RESULT> mapper) {
        return value != 0 ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is not zero.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(char, CharFunction)
    /// @see #mapIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotZero(char value, CharFunction<? extends RESULT> mapper) {
        return value != 0 ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(char, CharFunction)
    /// @see #mapNonNullIfNotZero(char, CharFunction)
    /// @see #mapNonNullIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElse(char value, CharFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value != 0 ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is zero.
    ///
    /// @return The mapped value, or `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotZero(char, CharFunction)
    /// @see #mapNonNullIfNotZero(char, CharFunction)
    /// @see #mapIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElse(char value, CharFunction<? extends RESULT> mapper, RESULT orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @see #mapIfNotZero(char, CharFunction)
    /// @see #mapNonNullIfNotZero(char, CharFunction)
    /// @see #mapIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotZeroOrElseGet(char value, CharFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value != 0 ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is zero.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is zero.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotZero(char, CharFunction)
    /// @see #mapNonNullIfNotZero(char, CharFunction)
    /// @see #mapIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotZeroOrElseGet(char value, CharFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value != 0 ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `char` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is zero.
    ///
    /// @see #mapIfNotZero(char, CharFunction)
    /// @see #mapNonNullIfNotZero(char, CharFunction)
    /// @see #mapIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotZeroOrThrow(
            char value,
            CharFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            throw exception.get();
        }
        
        return mapper.apply(value);
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is not zero.
    ///
    /// If the value is zero, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `char` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is zero.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is zero.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotZero(char, CharFunction)
    /// @see #mapNonNullIfNotZero(char, CharFunction)
    /// @see #mapIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapNonNullIfNotZeroOrElse(char, CharFunction, Object)
    /// @see #mapIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotZeroOrElseGet(char, CharFunction, Supplier)
    /// @see #mapIfNotZeroOrThrow(char, CharFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotZeroOrThrow(
            char value,
            CharFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value == 0) {
            throw exception.get();
        }
        
        return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
    }
    
    // ========== IN RANGE ==========
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @see #mapNonNullIfInRange(char, char, char, CharFunction)
    /// @see #mapIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRange(char value, char min, char max, CharFunction<? extends @Nullable RESULT> mapper) {
        return (value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfInRange(char, char, char, CharFunction)
    /// @see #mapIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfInRange(char value, char min, char max, CharFunction<? extends RESULT> mapper) {
        return (value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElse(char value, char min, char max, CharFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfInRange(char, char, char, CharFunction)
    /// @see #mapIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElse(char value, char min, char max, CharFunction<? extends RESULT> mapper, RESULT orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @see #mapIfInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfInRange(char, char, char, CharFunction)
    /// @see #mapIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfInRangeOrElseGet(char value, char min, char max, CharFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return (value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is outside the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is outside the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfInRange(char, char, char, CharFunction)
    /// @see #mapIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfInRangeOrElseGet(char value, char min, char max, CharFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return (value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `char` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is outside the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is outside the given range.
    ///
    /// @see #mapIfInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfInRange(char, char, char, CharFunction)
    /// @see #mapIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfInRangeOrThrow(
            char value,
            char min,
            char max,
            CharFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < min || value > max) {
            throw exception.get();
        }
        
        return mapper.apply(value);
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is within the given range.
    ///
    /// If the value is outside the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `char` value to map.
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
    /// @see #mapIfInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfInRange(char, char, char, CharFunction)
    /// @see #mapIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfInRangeOrThrow(
            char value,
            char min,
            char max,
            CharFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value < min || value > max) {
            throw exception.get();
        }
        
        return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
    }
    
    // ========== NOT IN RANGE ==========
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @see #mapNonNullIfNotInRange(char, char, char, CharFunction)
    /// @see #mapIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRange(char value, char min, char max, CharFunction<? extends @Nullable RESULT> mapper) {
        return !(value >= min && value <= max) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfNotInRange(char, char, char, CharFunction)
    /// @see #mapIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapNonNullIfNotInRange(char value, char min, char max, CharFunction<? extends RESULT> mapper) {
        return !(value >= min && value <= max) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfNotInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElse(char value, char min, char max, CharFunction<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is within the given range.
    ///
    /// @return The mapped value, or `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfNotInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfNotInRange(char, char, char, CharFunction)
    /// @see #mapIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElse(char value, char min, char max, CharFunction<? extends RESULT> mapper, RESULT orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @see #mapIfNotInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfNotInRange(char, char, char, CharFunction)
    /// @see #mapIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfNotInRangeOrElseGet(char value, char min, char max, CharFunction<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return !(value >= min && value <= max) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the value of `orElse` will be returned instead.
    ///
    /// @param value  The `char` value to map.
    /// @param min    The lower bound of the range, inclusive.
    /// @param max    The upper bound of the range, inclusive.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is within the given range.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is within the given range.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfNotInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfNotInRange(char, char, char, CharFunction)
    /// @see #mapIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfNotInRangeOrElseGet(char value, char min, char max, CharFunction<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return !(value >= min && value <= max) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `char` value to map.
    /// @param min       The lower bound of the range, inclusive.
    /// @param max       The upper bound of the range, inclusive.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is within the given range.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is within the given range.
    ///
    /// @see #mapIfNotInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfNotInRange(char, char, char, CharFunction)
    /// @see #mapIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfNotInRangeOrThrow(
            char value,
            char min,
            char max,
            CharFunction<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            throw exception.get();
        }
        
        return mapper.apply(value);
    }
    
    ///
    /// Maps the given `char` value to a new value using the given mapper function if the value is outside the given range.
    ///
    /// If the value is within the given range, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The `char` value to map.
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
    /// @see #mapIfNotInRange(char, char, char, CharFunction)
    /// @see #mapNonNullIfNotInRange(char, char, char, CharFunction)
    /// @see #mapIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapNonNullIfNotInRangeOrElse(char, char, char, CharFunction, Object)
    /// @see #mapIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapNonNullIfNotInRangeOrElseGet(char, char, char, CharFunction, Supplier)
    /// @see #mapIfNotInRangeOrThrow(char, char, char, CharFunction, Supplier)
    ///
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfNotInRangeOrThrow(
            char value,
            char min,
            char max,
            CharFunction<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value >= min && value <= max) {
            throw exception.get();
        }
        
        return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
    }
}
