package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import dev.satherov.zelqro.function.ToBooleanFunction;
import dev.satherov.zelqro.function.ToByteFunction;
import dev.satherov.zelqro.function.ToCharFunction;
import dev.satherov.zelqro.function.ToFloatFunction;
import dev.satherov.zelqro.function.ToShortFunction;
import dev.satherov.zelqro.result.Result;
import dev.satherov.zelqro.supplier.ByteSupplier;
import dev.satherov.zelqro.supplier.CharSupplier;
import dev.satherov.zelqro.supplier.FloatSupplier;
import dev.satherov.zelqro.supplier.ShortSupplier;
import dev.satherov.zelqro.utils.ReflectionUtils;

import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.Function;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

///
/// Maps values that may be `null` to new values.
///
@UtilityClass
public class ObjectMapping {
    
    // ========== DEFAULT ==========
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null`.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is `null`.
    ///
    /// @see #mapNonNull(Object, Function)
    /// @see #mapOrElse(Object, Function, Object)
    /// @see #mapNonNullOrElse(Object, Function, Object)
    /// @see #mapOrElseGet(Object, Function, Supplier)
    /// @see #mapNonNullOrElseGet(Object, Function, Supplier)
    /// @see #mapOrThrow(Object, Function, Supplier)
    /// @see #mapNonNullOrThrow(Object, Function, Supplier)
    ///
    @Contract("null, _ -> null")
    public static <INPUT, RESULT> @Nullable RESULT map(@Nullable INPUT value, Function<? super INPUT, ? extends @Nullable RESULT> mapper) {
        return value == null ? null : mapper.apply(value);
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null`.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is `null`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #map(Object, Function)
    /// @see #mapOrElse(Object, Function, Object)
    /// @see #mapNonNullOrElse(Object, Function, Object)
    /// @see #mapOrElseGet(Object, Function, Supplier)
    /// @see #mapNonNullOrElseGet(Object, Function, Supplier)
    /// @see #mapOrThrow(Object, Function, Supplier)
    /// @see #mapNonNullOrThrow(Object, Function, Supplier)
    ///
    @Contract("null, _ -> null; !null, _ -> !null")
    public static <INPUT, RESULT> @Nullable RESULT mapNonNull(@Nullable INPUT value, Function<? super INPUT, ? extends RESULT> mapper) {
        return value == null ? null : Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `null`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null`.
    ///
    /// @see #map(Object, Function)
    /// @see #mapNonNull(Object, Function)
    /// @see #mapNonNullOrElse(Object, Function, Object)
    /// @see #mapOrElseGet(Object, Function, Supplier)
    /// @see #mapNonNullOrElseGet(Object, Function, Supplier)
    /// @see #mapOrThrow(Object, Function, Supplier)
    /// @see #mapNonNullOrThrow(Object, Function, Supplier)
    ///
    @Contract("null, _, _ -> param3")
    public static <INPUT, RESULT> @Nullable RESULT mapOrElse(@Nullable INPUT value, Function<? super INPUT, ? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value == null ? orElse : mapper.apply(value);
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `null`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #map(Object, Function)
    /// @see #mapNonNull(Object, Function)
    /// @see #mapOrElse(Object, Function, Object)
    /// @see #mapOrElseGet(Object, Function, Supplier)
    /// @see #mapNonNullOrElseGet(Object, Function, Supplier)
    /// @see #mapOrThrow(Object, Function, Supplier)
    /// @see #mapNonNullOrThrow(Object, Function, Supplier)
    ///
    @Contract("null, _, _ -> param3")
    public static <INPUT, RESULT> RESULT mapNonNullOrElse(@Nullable INPUT value, Function<? super INPUT, ? extends RESULT> mapper, RESULT orElse) {
        return value == null ?
                Objects.requireNonNull(orElse) :
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `null`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null`.
    ///
    /// @see #map(Object, Function)
    /// @see #mapNonNull(Object, Function)
    /// @see #mapOrElse(Object, Function, Object)
    /// @see #mapNonNullOrElse(Object, Function, Object)
    /// @see #mapNonNullOrElseGet(Object, Function, Supplier)
    /// @see #mapOrThrow(Object, Function, Supplier)
    /// @see #mapNonNullOrThrow(Object, Function, Supplier)
    ///
    public static <INPUT, RESULT> @Nullable RESULT mapOrElseGet(
            @Nullable INPUT value,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper,
            Supplier<? extends @Nullable RESULT> orElse
    ) {
        return value == null ? orElse.get() : mapper.apply(value);
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `null`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #map(Object, Function)
    /// @see #mapNonNull(Object, Function)
    /// @see #mapOrElse(Object, Function, Object)
    /// @see #mapNonNullOrElse(Object, Function, Object)
    /// @see #mapOrElseGet(Object, Function, Supplier)
    /// @see #mapOrThrow(Object, Function, Supplier)
    /// @see #mapNonNullOrThrow(Object, Function, Supplier)
    ///
    public static <INPUT, RESULT> RESULT mapNonNullOrElseGet(@Nullable INPUT value, Function<? super INPUT, ? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value == null ?
                Objects.requireNonNull(orElse.get()) :
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null`.
    ///
    /// @see #map(Object, Function)
    /// @see #mapNonNull(Object, Function)
    /// @see #mapOrElse(Object, Function, Object)
    /// @see #mapNonNullOrElse(Object, Function, Object)
    /// @see #mapOrElseGet(Object, Function, Supplier)
    /// @see #mapNonNullOrElseGet(Object, Function, Supplier)
    /// @see #mapNonNullOrThrow(Object, Function, Supplier)
    ///
    @Contract("null, _, _ -> fail")
    public static <INPUT, RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapOrThrow(
            @Nullable INPUT value,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is `null`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #map(Object, Function)
    /// @see #mapNonNull(Object, Function)
    /// @see #mapOrElse(Object, Function, Object)
    /// @see #mapNonNullOrElse(Object, Function, Object)
    /// @see #mapOrElseGet(Object, Function, Supplier)
    /// @see #mapNonNullOrElseGet(Object, Function, Supplier)
    /// @see #mapOrThrow(Object, Function, Supplier)
    ///
    @Contract("null, _, _ -> fail")
    public static <INPUT, RESULT, EXCEPTION extends Throwable> RESULT mapNonNullOrThrow(
            @Nullable INPUT value,
            Function<? super INPUT, ? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to an `Optional` of a new value using the given mapper function if the value is not `null`.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The `Optional` of the mapped value, or an empty `Optional` if the value is `null` or the mapper function returns `null`.
    ///
    public static <INPUT, RESULT> Optional<RESULT> mapToOptional(@Nullable INPUT value, Function<? super INPUT, ? extends @Nullable RESULT> mapper) {
        return value == null ? Optional.empty() : Optional.ofNullable(mapper.apply(value));
    }
    
    ///
    /// Maps the given value to a success holding a new value using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, a failure holding the error of `error` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param error  The supplier of the error, only called if the value is `null`.
    ///
    /// @return The success holding the mapped value, which is `null` if the mapper function returns `null`, or the failure if the value is `null`.
    ///
    public static <INPUT, RESULT extends @Nullable Object, ERROR> Result<RESULT, ERROR> mapToResult(
            @Nullable INPUT value,
            Function<? super INPUT, ? extends RESULT> mapper,
            Supplier<? extends ERROR> error
    ) {
        return value == null ? Result.error(error.get()) : Result.ok(mapper.apply(value));
    }
    
    // ========== PREDICATE ==========
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapNonNullIf(Object, Predicate, Function)
    /// @see #mapIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapNonNullIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapIfOrThrow(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrThrow(Object, Predicate, Function, Supplier)
    ///
    @Contract("null, _, _ -> null")
    public static <INPUT, RESULT> @Nullable RESULT mapIf(@Nullable INPUT value, Predicate<? super INPUT> predicate, Function<? super INPUT, ? extends @Nullable RESULT> mapper) {
        return (value != null && predicate.test(value)) ? mapper.apply(value) : null;
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is `null` or the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(Object, Predicate, Function)
    /// @see #mapIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapNonNullIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapIfOrThrow(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrThrow(Object, Predicate, Function, Supplier)
    ///
    @Contract("null, _, _ -> null")
    public static <INPUT, RESULT> @Nullable RESULT mapNonNullIf(@Nullable INPUT value, Predicate<? super INPUT> predicate, Function<? super INPUT, ? extends RESULT> mapper) {
        return (value != null && predicate.test(value)) ? Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapIf(Object, Predicate, Function)
    /// @see #mapNonNullIf(Object, Predicate, Function)
    /// @see #mapNonNullIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapIfOrThrow(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrThrow(Object, Predicate, Function, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT, RESULT> @Nullable RESULT mapIfOrElse(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper,
            @Nullable RESULT orElse
    ) {
        return (value != null && predicate.test(value)) ? mapper.apply(value) : orElse;
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIf(Object, Predicate, Function)
    /// @see #mapNonNullIf(Object, Predicate, Function)
    /// @see #mapIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapIfOrThrow(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrThrow(Object, Predicate, Function, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT, RESULT> RESULT mapNonNullIfOrElse(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends RESULT> mapper,
            RESULT orElse
    ) {
        return (value != null && predicate.test(value)) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapIf(Object, Predicate, Function)
    /// @see #mapNonNullIf(Object, Predicate, Function)
    /// @see #mapIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapNonNullIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapNonNullIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapIfOrThrow(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrThrow(Object, Predicate, Function, Supplier)
    ///
    public static <INPUT, RESULT> @Nullable RESULT mapIfOrElseGet(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper,
            Supplier<? extends @Nullable RESULT> orElse
    ) {
        return (value != null && predicate.test(value)) ? mapper.apply(value) : orElse.get();
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIf(Object, Predicate, Function)
    /// @see #mapNonNullIf(Object, Predicate, Function)
    /// @see #mapIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapNonNullIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapIfOrThrow(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrThrow(Object, Predicate, Function, Supplier)
    ///
    public static <INPUT, RESULT> RESULT mapNonNullIfOrElseGet(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends RESULT> mapper,
            Supplier<? extends RESULT> orElse
    ) {
        return (value != null && predicate.test(value)) ?
                Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapIf(Object, Predicate, Function)
    /// @see #mapNonNullIf(Object, Predicate, Function)
    /// @see #mapIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapNonNullIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrThrow(Object, Predicate, Function, Supplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfOrThrow(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null && predicate.test(value)) {
            return mapper.apply(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is `null` or the predicate returns `false`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIf(Object, Predicate, Function)
    /// @see #mapNonNullIf(Object, Predicate, Function)
    /// @see #mapIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapNonNullIfOrElse(Object, Predicate, Function, Object)
    /// @see #mapIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapNonNullIfOrElseGet(Object, Predicate, Function, Supplier)
    /// @see #mapIfOrThrow(Object, Predicate, Function, Supplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfOrThrow(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null && predicate.test(value)) {
            return Objects.requireNonNull(mapper.apply(value), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== INSTANCE OF ==========
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is an instance of the given type.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not an instance of the given type.
    ///
    /// @see #mapNonNullIfInstanceOf(Object, Class, Function)
    /// @see #mapIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapNonNullIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    ///
    @Contract("null, _, _ -> null")
    public static <INPUT, RESULT> @Nullable RESULT mapIfInstanceOf(@Nullable Object value, Class<INPUT> type, Function<? super INPUT, ? extends @Nullable RESULT> mapper) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.apply(wrapper.cast(value)) : null;
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is an instance of the given type.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is not an instance of the given type.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfInstanceOf(Object, Class, Function)
    /// @see #mapIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapNonNullIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    ///
    @Contract("null, _, _ -> null")
    public static <INPUT, RESULT> @Nullable RESULT mapNonNullIfInstanceOf(@Nullable Object value, Class<INPUT> type, Function<? super INPUT, ? extends RESULT> mapper) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? Objects.requireNonNull(mapper.apply(wrapper.cast(value)), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapIfInstanceOf(Object, Class, Function)
    /// @see #mapNonNullIfInstanceOf(Object, Class, Function)
    /// @see #mapNonNullIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT, RESULT> @Nullable RESULT mapIfInstanceOfOrElse(
            @Nullable Object value,
            Class<INPUT> type,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper,
            @Nullable RESULT orElse
    ) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.apply(wrapper.cast(value)) : orElse;
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or `orElse` if the value is not an instance of the given type.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfInstanceOf(Object, Class, Function)
    /// @see #mapNonNullIfInstanceOf(Object, Class, Function)
    /// @see #mapIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT, RESULT> RESULT mapNonNullIfInstanceOfOrElse(@Nullable Object value, Class<INPUT> type, Function<? super INPUT, ? extends RESULT> mapper, RESULT orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ?
                Objects.requireNonNull(mapper.apply(wrapper.cast(value)), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapIfInstanceOf(Object, Class, Function)
    /// @see #mapNonNullIfInstanceOf(Object, Class, Function)
    /// @see #mapIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapNonNullIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapNonNullIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    ///
    public static <INPUT, RESULT> @Nullable RESULT mapIfInstanceOfOrElseGet(
            @Nullable Object value,
            Class<INPUT> type,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper,
            Supplier<? extends @Nullable RESULT> orElse
    ) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.apply(wrapper.cast(value)) : orElse.get();
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not an instance of the given type.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfInstanceOf(Object, Class, Function)
    /// @see #mapNonNullIfInstanceOf(Object, Class, Function)
    /// @see #mapIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapNonNullIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    ///
    public static <INPUT, RESULT> RESULT mapNonNullIfInstanceOfOrElseGet(
            @Nullable Object value,
            Class<INPUT> type,
            Function<? super INPUT, ? extends RESULT> mapper,
            Supplier<? extends RESULT> orElse
    ) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ?
                Objects.requireNonNull(mapper.apply(wrapper.cast(value)), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param type      The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not an instance of the given type.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not an instance of the given type.
    ///
    /// @see #mapIfInstanceOf(Object, Class, Function)
    /// @see #mapNonNullIfInstanceOf(Object, Class, Function)
    /// @see #mapIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapNonNullIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfInstanceOfOrThrow(
            @Nullable Object value,
            Class<INPUT> type,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        if (wrapper.isInstance(value)) {
            return mapper.apply(wrapper.cast(value));
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a new value using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param type      The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not an instance of the given type.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is not an instance of the given type.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfInstanceOf(Object, Class, Function)
    /// @see #mapNonNullIfInstanceOf(Object, Class, Function)
    /// @see #mapIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapNonNullIfInstanceOfOrElse(Object, Class, Function, Object)
    /// @see #mapIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapNonNullIfInstanceOfOrElseGet(Object, Class, Function, Supplier)
    /// @see #mapIfInstanceOfOrThrow(Object, Class, Function, Supplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfInstanceOfOrThrow(
            @Nullable Object value,
            Class<INPUT> type,
            Function<? super INPUT, ? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        if (wrapper.isInstance(value)) {
            return Objects.requireNonNull(mapper.apply(wrapper.cast(value)), "Mapper function must not return null");
        }
        
        throw exception.get();
    }
    
    // ========== PRIMITIVE ==========
    
    ///
    /// Maps the given value to a `boolean` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `null`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null`.
    ///
    /// @see #mapToBooleanOrElseGet(Object, ToBooleanFunction, BooleanSupplier)
    /// @see #mapToBooleanOrThrow(Object, ToBooleanFunction, Supplier)
    ///
    @Contract("null, _, _ -> param3")
    public static <INPUT> boolean mapToBooleanOrElse(@Nullable INPUT value, ToBooleanFunction<? super INPUT> mapper, boolean orElse) {
        return value == null ? orElse : mapper.applyAsBoolean(value);
    }
    
    ///
    /// Maps the given value to a `boolean` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `null`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null`.
    ///
    /// @see #mapToBooleanOrElse(Object, ToBooleanFunction, boolean)
    /// @see #mapToBooleanOrThrow(Object, ToBooleanFunction, Supplier)
    ///
    public static <INPUT> boolean mapToBooleanOrElseGet(@Nullable INPUT value, ToBooleanFunction<? super INPUT> mapper, BooleanSupplier orElse) {
        return value == null ? orElse.getAsBoolean() : mapper.applyAsBoolean(value);
    }
    
    ///
    /// Maps the given value to a `boolean` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null`.
    ///
    /// @see #mapToBooleanOrElse(Object, ToBooleanFunction, boolean)
    /// @see #mapToBooleanOrElseGet(Object, ToBooleanFunction, BooleanSupplier)
    ///
    @Contract("null, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> boolean mapToBooleanOrThrow(
            @Nullable INPUT value,
            ToBooleanFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null) {
            return mapper.applyAsBoolean(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `byte` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `null`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null`.
    ///
    /// @see #mapToByteOrElseGet(Object, ToByteFunction, ByteSupplier)
    /// @see #mapToByteOrThrow(Object, ToByteFunction, Supplier)
    ///
    @Contract("null, _, _ -> param3")
    public static <INPUT> byte mapToByteOrElse(@Nullable INPUT value, ToByteFunction<? super INPUT> mapper, byte orElse) {
        return value == null ? orElse : mapper.applyAsByte(value);
    }
    
    ///
    /// Maps the given value to a `byte` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `null`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null`.
    ///
    /// @see #mapToByteOrElse(Object, ToByteFunction, byte)
    /// @see #mapToByteOrThrow(Object, ToByteFunction, Supplier)
    ///
    public static <INPUT> byte mapToByteOrElseGet(@Nullable INPUT value, ToByteFunction<? super INPUT> mapper, ByteSupplier orElse) {
        return value == null ? orElse.getAsByte() : mapper.applyAsByte(value);
    }
    
    ///
    /// Maps the given value to a `byte` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null`.
    ///
    /// @see #mapToByteOrElse(Object, ToByteFunction, byte)
    /// @see #mapToByteOrElseGet(Object, ToByteFunction, ByteSupplier)
    ///
    @Contract("null, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> byte mapToByteOrThrow(
            @Nullable INPUT value,
            ToByteFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null) {
            return mapper.applyAsByte(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `short` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `null`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null`.
    ///
    /// @see #mapToShortOrElseGet(Object, ToShortFunction, ShortSupplier)
    /// @see #mapToShortOrThrow(Object, ToShortFunction, Supplier)
    ///
    @Contract("null, _, _ -> param3")
    public static <INPUT> short mapToShortOrElse(@Nullable INPUT value, ToShortFunction<? super INPUT> mapper, short orElse) {
        return value == null ? orElse : mapper.applyAsShort(value);
    }
    
    ///
    /// Maps the given value to a `short` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `null`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null`.
    ///
    /// @see #mapToShortOrElse(Object, ToShortFunction, short)
    /// @see #mapToShortOrThrow(Object, ToShortFunction, Supplier)
    ///
    public static <INPUT> short mapToShortOrElseGet(@Nullable INPUT value, ToShortFunction<? super INPUT> mapper, ShortSupplier orElse) {
        return value == null ? orElse.getAsShort() : mapper.applyAsShort(value);
    }
    
    ///
    /// Maps the given value to a `short` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null`.
    ///
    /// @see #mapToShortOrElse(Object, ToShortFunction, short)
    /// @see #mapToShortOrElseGet(Object, ToShortFunction, ShortSupplier)
    ///
    @Contract("null, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> short mapToShortOrThrow(
            @Nullable INPUT value,
            ToShortFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null) {
            return mapper.applyAsShort(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `char` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `null`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null`.
    ///
    /// @see #mapToCharOrElseGet(Object, ToCharFunction, CharSupplier)
    /// @see #mapToCharOrThrow(Object, ToCharFunction, Supplier)
    ///
    @Contract("null, _, _ -> param3")
    public static <INPUT> char mapToCharOrElse(@Nullable INPUT value, ToCharFunction<? super INPUT> mapper, char orElse) {
        return value == null ? orElse : mapper.applyAsChar(value);
    }
    
    ///
    /// Maps the given value to a `char` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `null`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null`.
    ///
    /// @see #mapToCharOrElse(Object, ToCharFunction, char)
    /// @see #mapToCharOrThrow(Object, ToCharFunction, Supplier)
    ///
    public static <INPUT> char mapToCharOrElseGet(@Nullable INPUT value, ToCharFunction<? super INPUT> mapper, CharSupplier orElse) {
        return value == null ? orElse.getAsChar() : mapper.applyAsChar(value);
    }
    
    ///
    /// Maps the given value to a `char` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null`.
    ///
    /// @see #mapToCharOrElse(Object, ToCharFunction, char)
    /// @see #mapToCharOrElseGet(Object, ToCharFunction, CharSupplier)
    ///
    @Contract("null, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> char mapToCharOrThrow(
            @Nullable INPUT value,
            ToCharFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null) {
            return mapper.applyAsChar(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to an `int` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `null`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null`.
    ///
    /// @see #mapToIntOrElseGet(Object, ToIntFunction, IntSupplier)
    /// @see #mapToIntOrThrow(Object, ToIntFunction, Supplier)
    ///
    @Contract("null, _, _ -> param3")
    public static <INPUT> int mapToIntOrElse(@Nullable INPUT value, ToIntFunction<? super INPUT> mapper, int orElse) {
        return value == null ? orElse : mapper.applyAsInt(value);
    }
    
    ///
    /// Maps the given value to an `int` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `null`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null`.
    ///
    /// @see #mapToIntOrElse(Object, ToIntFunction, int)
    /// @see #mapToIntOrThrow(Object, ToIntFunction, Supplier)
    ///
    public static <INPUT> int mapToIntOrElseGet(@Nullable INPUT value, ToIntFunction<? super INPUT> mapper, IntSupplier orElse) {
        return value == null ? orElse.getAsInt() : mapper.applyAsInt(value);
    }
    
    ///
    /// Maps the given value to an `int` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null`.
    ///
    /// @see #mapToIntOrElse(Object, ToIntFunction, int)
    /// @see #mapToIntOrElseGet(Object, ToIntFunction, IntSupplier)
    ///
    @Contract("null, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> int mapToIntOrThrow(
            @Nullable INPUT value,
            ToIntFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null) {
            return mapper.applyAsInt(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `long` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `null`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null`.
    ///
    /// @see #mapToLongOrElseGet(Object, ToLongFunction, LongSupplier)
    /// @see #mapToLongOrThrow(Object, ToLongFunction, Supplier)
    ///
    @Contract("null, _, _ -> param3")
    public static <INPUT> long mapToLongOrElse(@Nullable INPUT value, ToLongFunction<? super INPUT> mapper, long orElse) {
        return value == null ? orElse : mapper.applyAsLong(value);
    }
    
    ///
    /// Maps the given value to a `long` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `null`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null`.
    ///
    /// @see #mapToLongOrElse(Object, ToLongFunction, long)
    /// @see #mapToLongOrThrow(Object, ToLongFunction, Supplier)
    ///
    public static <INPUT> long mapToLongOrElseGet(@Nullable INPUT value, ToLongFunction<? super INPUT> mapper, LongSupplier orElse) {
        return value == null ? orElse.getAsLong() : mapper.applyAsLong(value);
    }
    
    ///
    /// Maps the given value to a `long` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null`.
    ///
    /// @see #mapToLongOrElse(Object, ToLongFunction, long)
    /// @see #mapToLongOrElseGet(Object, ToLongFunction, LongSupplier)
    ///
    @Contract("null, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> long mapToLongOrThrow(
            @Nullable INPUT value,
            ToLongFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null) {
            return mapper.applyAsLong(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `float` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `null`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null`.
    ///
    /// @see #mapToFloatOrElseGet(Object, ToFloatFunction, FloatSupplier)
    /// @see #mapToFloatOrThrow(Object, ToFloatFunction, Supplier)
    ///
    @Contract("null, _, _ -> param3")
    public static <INPUT> float mapToFloatOrElse(@Nullable INPUT value, ToFloatFunction<? super INPUT> mapper, float orElse) {
        return value == null ? orElse : mapper.applyAsFloat(value);
    }
    
    ///
    /// Maps the given value to a `float` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `null`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null`.
    ///
    /// @see #mapToFloatOrElse(Object, ToFloatFunction, float)
    /// @see #mapToFloatOrThrow(Object, ToFloatFunction, Supplier)
    ///
    public static <INPUT> float mapToFloatOrElseGet(@Nullable INPUT value, ToFloatFunction<? super INPUT> mapper, FloatSupplier orElse) {
        return value == null ? orElse.getAsFloat() : mapper.applyAsFloat(value);
    }
    
    ///
    /// Maps the given value to a `float` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null`.
    ///
    /// @see #mapToFloatOrElse(Object, ToFloatFunction, float)
    /// @see #mapToFloatOrElseGet(Object, ToFloatFunction, FloatSupplier)
    ///
    @Contract("null, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> float mapToFloatOrThrow(
            @Nullable INPUT value,
            ToFloatFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null) {
            return mapper.applyAsFloat(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `double` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `null`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null`.
    ///
    /// @see #mapToDoubleOrElseGet(Object, ToDoubleFunction, DoubleSupplier)
    /// @see #mapToDoubleOrThrow(Object, ToDoubleFunction, Supplier)
    ///
    @Contract("null, _, _ -> param3")
    public static <INPUT> double mapToDoubleOrElse(@Nullable INPUT value, ToDoubleFunction<? super INPUT> mapper, double orElse) {
        return value == null ? orElse : mapper.applyAsDouble(value);
    }
    
    ///
    /// Maps the given value to a `double` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `null`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null`.
    ///
    /// @see #mapToDoubleOrElse(Object, ToDoubleFunction, double)
    /// @see #mapToDoubleOrThrow(Object, ToDoubleFunction, Supplier)
    ///
    public static <INPUT> double mapToDoubleOrElseGet(@Nullable INPUT value, ToDoubleFunction<? super INPUT> mapper, DoubleSupplier orElse) {
        return value == null ? orElse.getAsDouble() : mapper.applyAsDouble(value);
    }
    
    ///
    /// Maps the given value to a `double` using the given mapper function if the value is not `null`.
    ///
    /// If the value is `null`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null`.
    ///
    /// @see #mapToDoubleOrElse(Object, ToDoubleFunction, double)
    /// @see #mapToDoubleOrElseGet(Object, ToDoubleFunction, DoubleSupplier)
    ///
    @Contract("null, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> double mapToDoubleOrThrow(
            @Nullable INPUT value,
            ToDoubleFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null) {
            return mapper.applyAsDouble(value);
        }
        
        throw exception.get();
    }
    
    // ========== PRIMITIVE PREDICATE ==========
    
    ///
    /// Maps the given value to a `boolean` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToBooleanIfOrElseGet(Object, Predicate, ToBooleanFunction, BooleanSupplier)
    /// @see #mapToBooleanIfOrThrow(Object, Predicate, ToBooleanFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> boolean mapToBooleanIfOrElse(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToBooleanFunction<? super INPUT> mapper, boolean orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsBoolean(value) : orElse;
    }
    
    ///
    /// Maps the given value to a `boolean` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToBooleanIfOrElse(Object, Predicate, ToBooleanFunction, boolean)
    /// @see #mapToBooleanIfOrThrow(Object, Predicate, ToBooleanFunction, Supplier)
    ///
    public static <INPUT> boolean mapToBooleanIfOrElseGet(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            ToBooleanFunction<? super INPUT> mapper,
            BooleanSupplier orElse
    ) {
        return (value != null && predicate.test(value)) ? mapper.applyAsBoolean(value) : orElse.getAsBoolean();
    }
    
    ///
    /// Maps the given value to a `boolean` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToBooleanIfOrElse(Object, Predicate, ToBooleanFunction, boolean)
    /// @see #mapToBooleanIfOrElseGet(Object, Predicate, ToBooleanFunction, BooleanSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> boolean mapToBooleanIfOrThrow(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            ToBooleanFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null && predicate.test(value)) {
            return mapper.applyAsBoolean(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `byte` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToByteIfOrElseGet(Object, Predicate, ToByteFunction, ByteSupplier)
    /// @see #mapToByteIfOrThrow(Object, Predicate, ToByteFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> byte mapToByteIfOrElse(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToByteFunction<? super INPUT> mapper, byte orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsByte(value) : orElse;
    }
    
    ///
    /// Maps the given value to a `byte` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToByteIfOrElse(Object, Predicate, ToByteFunction, byte)
    /// @see #mapToByteIfOrThrow(Object, Predicate, ToByteFunction, Supplier)
    ///
    public static <INPUT> byte mapToByteIfOrElseGet(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToByteFunction<? super INPUT> mapper, ByteSupplier orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsByte(value) : orElse.getAsByte();
    }
    
    ///
    /// Maps the given value to a `byte` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToByteIfOrElse(Object, Predicate, ToByteFunction, byte)
    /// @see #mapToByteIfOrElseGet(Object, Predicate, ToByteFunction, ByteSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> byte mapToByteIfOrThrow(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            ToByteFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null && predicate.test(value)) {
            return mapper.applyAsByte(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `short` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToShortIfOrElseGet(Object, Predicate, ToShortFunction, ShortSupplier)
    /// @see #mapToShortIfOrThrow(Object, Predicate, ToShortFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> short mapToShortIfOrElse(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToShortFunction<? super INPUT> mapper, short orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsShort(value) : orElse;
    }
    
    ///
    /// Maps the given value to a `short` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToShortIfOrElse(Object, Predicate, ToShortFunction, short)
    /// @see #mapToShortIfOrThrow(Object, Predicate, ToShortFunction, Supplier)
    ///
    public static <INPUT> short mapToShortIfOrElseGet(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToShortFunction<? super INPUT> mapper, ShortSupplier orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsShort(value) : orElse.getAsShort();
    }
    
    ///
    /// Maps the given value to a `short` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToShortIfOrElse(Object, Predicate, ToShortFunction, short)
    /// @see #mapToShortIfOrElseGet(Object, Predicate, ToShortFunction, ShortSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> short mapToShortIfOrThrow(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            ToShortFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null && predicate.test(value)) {
            return mapper.applyAsShort(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `char` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToCharIfOrElseGet(Object, Predicate, ToCharFunction, CharSupplier)
    /// @see #mapToCharIfOrThrow(Object, Predicate, ToCharFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> char mapToCharIfOrElse(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToCharFunction<? super INPUT> mapper, char orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsChar(value) : orElse;
    }
    
    ///
    /// Maps the given value to a `char` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToCharIfOrElse(Object, Predicate, ToCharFunction, char)
    /// @see #mapToCharIfOrThrow(Object, Predicate, ToCharFunction, Supplier)
    ///
    public static <INPUT> char mapToCharIfOrElseGet(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToCharFunction<? super INPUT> mapper, CharSupplier orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsChar(value) : orElse.getAsChar();
    }
    
    ///
    /// Maps the given value to a `char` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToCharIfOrElse(Object, Predicate, ToCharFunction, char)
    /// @see #mapToCharIfOrElseGet(Object, Predicate, ToCharFunction, CharSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> char mapToCharIfOrThrow(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            ToCharFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null && predicate.test(value)) {
            return mapper.applyAsChar(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to an `int` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToIntIfOrElseGet(Object, Predicate, ToIntFunction, IntSupplier)
    /// @see #mapToIntIfOrThrow(Object, Predicate, ToIntFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> int mapToIntIfOrElse(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToIntFunction<? super INPUT> mapper, int orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsInt(value) : orElse;
    }
    
    ///
    /// Maps the given value to an `int` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToIntIfOrElse(Object, Predicate, ToIntFunction, int)
    /// @see #mapToIntIfOrThrow(Object, Predicate, ToIntFunction, Supplier)
    ///
    public static <INPUT> int mapToIntIfOrElseGet(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToIntFunction<? super INPUT> mapper, IntSupplier orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsInt(value) : orElse.getAsInt();
    }
    
    ///
    /// Maps the given value to an `int` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToIntIfOrElse(Object, Predicate, ToIntFunction, int)
    /// @see #mapToIntIfOrElseGet(Object, Predicate, ToIntFunction, IntSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> int mapToIntIfOrThrow(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            ToIntFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null && predicate.test(value)) {
            return mapper.applyAsInt(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `long` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToLongIfOrElseGet(Object, Predicate, ToLongFunction, LongSupplier)
    /// @see #mapToLongIfOrThrow(Object, Predicate, ToLongFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> long mapToLongIfOrElse(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToLongFunction<? super INPUT> mapper, long orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsLong(value) : orElse;
    }
    
    ///
    /// Maps the given value to a `long` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToLongIfOrElse(Object, Predicate, ToLongFunction, long)
    /// @see #mapToLongIfOrThrow(Object, Predicate, ToLongFunction, Supplier)
    ///
    public static <INPUT> long mapToLongIfOrElseGet(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToLongFunction<? super INPUT> mapper, LongSupplier orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsLong(value) : orElse.getAsLong();
    }
    
    ///
    /// Maps the given value to a `long` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToLongIfOrElse(Object, Predicate, ToLongFunction, long)
    /// @see #mapToLongIfOrElseGet(Object, Predicate, ToLongFunction, LongSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> long mapToLongIfOrThrow(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            ToLongFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null && predicate.test(value)) {
            return mapper.applyAsLong(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `float` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToFloatIfOrElseGet(Object, Predicate, ToFloatFunction, FloatSupplier)
    /// @see #mapToFloatIfOrThrow(Object, Predicate, ToFloatFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> float mapToFloatIfOrElse(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToFloatFunction<? super INPUT> mapper, float orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsFloat(value) : orElse;
    }
    
    ///
    /// Maps the given value to a `float` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToFloatIfOrElse(Object, Predicate, ToFloatFunction, float)
    /// @see #mapToFloatIfOrThrow(Object, Predicate, ToFloatFunction, Supplier)
    ///
    public static <INPUT> float mapToFloatIfOrElseGet(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToFloatFunction<? super INPUT> mapper, FloatSupplier orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsFloat(value) : orElse.getAsFloat();
    }
    
    ///
    /// Maps the given value to a `float` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToFloatIfOrElse(Object, Predicate, ToFloatFunction, float)
    /// @see #mapToFloatIfOrElseGet(Object, Predicate, ToFloatFunction, FloatSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> float mapToFloatIfOrThrow(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            ToFloatFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null && predicate.test(value)) {
            return mapper.applyAsFloat(value);
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `double` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToDoubleIfOrElseGet(Object, Predicate, ToDoubleFunction, DoubleSupplier)
    /// @see #mapToDoubleIfOrThrow(Object, Predicate, ToDoubleFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> double mapToDoubleIfOrElse(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToDoubleFunction<? super INPUT> mapper, double orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsDouble(value) : orElse;
    }
    
    ///
    /// Maps the given value to a `double` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the value of `orElse` will be returned instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param orElse    The supplier of the value to return if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToDoubleIfOrElse(Object, Predicate, ToDoubleFunction, double)
    /// @see #mapToDoubleIfOrThrow(Object, Predicate, ToDoubleFunction, Supplier)
    ///
    public static <INPUT> double mapToDoubleIfOrElseGet(@Nullable INPUT value, Predicate<? super INPUT> predicate, ToDoubleFunction<? super INPUT> mapper, DoubleSupplier orElse) {
        return (value != null && predicate.test(value)) ? mapper.applyAsDouble(value) : orElse.getAsDouble();
    }
    
    ///
    /// Maps the given value to a `double` using the given mapper function if the value is not `null` and the predicate returns `true`.
    ///
    /// If the value is `null` or the predicate returns `false`, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param predicate The predicate to check against.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `null` or the predicate returns `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `null` or the predicate returns `false`.
    ///
    /// @see #mapToDoubleIfOrElse(Object, Predicate, ToDoubleFunction, double)
    /// @see #mapToDoubleIfOrElseGet(Object, Predicate, ToDoubleFunction, DoubleSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> double mapToDoubleIfOrThrow(
            @Nullable INPUT value,
            Predicate<? super INPUT> predicate,
            ToDoubleFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value != null && predicate.test(value)) {
            return mapper.applyAsDouble(value);
        }
        
        throw exception.get();
    }
    
    // ========== PRIMITIVE INSTANCE OF ==========
    
    ///
    /// Maps the given value to a `boolean` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToBooleanIfInstanceOfOrElseGet(Object, Class, ToBooleanFunction, BooleanSupplier)
    /// @see #mapToBooleanIfInstanceOfOrThrow(Object, Class, ToBooleanFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> boolean mapToBooleanIfInstanceOfOrElse(@Nullable Object value, Class<INPUT> type, ToBooleanFunction<? super INPUT> mapper, boolean orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsBoolean(wrapper.cast(value)) : orElse;
    }
    
    ///
    /// Maps the given value to a `boolean` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToBooleanIfInstanceOfOrElse(Object, Class, ToBooleanFunction, boolean)
    /// @see #mapToBooleanIfInstanceOfOrThrow(Object, Class, ToBooleanFunction, Supplier)
    ///
    public static <INPUT> boolean mapToBooleanIfInstanceOfOrElseGet(@Nullable Object value, Class<INPUT> type, ToBooleanFunction<? super INPUT> mapper, BooleanSupplier orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsBoolean(wrapper.cast(value)) : orElse.getAsBoolean();
    }
    
    ///
    /// Maps the given value to a `boolean` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param type      The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not an instance of the given type.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not an instance of the given type.
    ///
    /// @see #mapToBooleanIfInstanceOfOrElse(Object, Class, ToBooleanFunction, boolean)
    /// @see #mapToBooleanIfInstanceOfOrElseGet(Object, Class, ToBooleanFunction, BooleanSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> boolean mapToBooleanIfInstanceOfOrThrow(
            @Nullable Object value,
            Class<INPUT> type,
            ToBooleanFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        if (wrapper.isInstance(value)) {
            return mapper.applyAsBoolean(wrapper.cast(value));
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `byte` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToByteIfInstanceOfOrElseGet(Object, Class, ToByteFunction, ByteSupplier)
    /// @see #mapToByteIfInstanceOfOrThrow(Object, Class, ToByteFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> byte mapToByteIfInstanceOfOrElse(@Nullable Object value, Class<INPUT> type, ToByteFunction<? super INPUT> mapper, byte orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsByte(wrapper.cast(value)) : orElse;
    }
    
    ///
    /// Maps the given value to a `byte` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToByteIfInstanceOfOrElse(Object, Class, ToByteFunction, byte)
    /// @see #mapToByteIfInstanceOfOrThrow(Object, Class, ToByteFunction, Supplier)
    ///
    public static <INPUT> byte mapToByteIfInstanceOfOrElseGet(@Nullable Object value, Class<INPUT> type, ToByteFunction<? super INPUT> mapper, ByteSupplier orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsByte(wrapper.cast(value)) : orElse.getAsByte();
    }
    
    ///
    /// Maps the given value to a `byte` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param type      The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not an instance of the given type.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not an instance of the given type.
    ///
    /// @see #mapToByteIfInstanceOfOrElse(Object, Class, ToByteFunction, byte)
    /// @see #mapToByteIfInstanceOfOrElseGet(Object, Class, ToByteFunction, ByteSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> byte mapToByteIfInstanceOfOrThrow(
            @Nullable Object value,
            Class<INPUT> type,
            ToByteFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        if (wrapper.isInstance(value)) {
            return mapper.applyAsByte(wrapper.cast(value));
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `short` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToShortIfInstanceOfOrElseGet(Object, Class, ToShortFunction, ShortSupplier)
    /// @see #mapToShortIfInstanceOfOrThrow(Object, Class, ToShortFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> short mapToShortIfInstanceOfOrElse(@Nullable Object value, Class<INPUT> type, ToShortFunction<? super INPUT> mapper, short orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsShort(wrapper.cast(value)) : orElse;
    }
    
    ///
    /// Maps the given value to a `short` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToShortIfInstanceOfOrElse(Object, Class, ToShortFunction, short)
    /// @see #mapToShortIfInstanceOfOrThrow(Object, Class, ToShortFunction, Supplier)
    ///
    public static <INPUT> short mapToShortIfInstanceOfOrElseGet(@Nullable Object value, Class<INPUT> type, ToShortFunction<? super INPUT> mapper, ShortSupplier orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsShort(wrapper.cast(value)) : orElse.getAsShort();
    }
    
    ///
    /// Maps the given value to a `short` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param type      The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not an instance of the given type.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not an instance of the given type.
    ///
    /// @see #mapToShortIfInstanceOfOrElse(Object, Class, ToShortFunction, short)
    /// @see #mapToShortIfInstanceOfOrElseGet(Object, Class, ToShortFunction, ShortSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> short mapToShortIfInstanceOfOrThrow(
            @Nullable Object value,
            Class<INPUT> type,
            ToShortFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        if (wrapper.isInstance(value)) {
            return mapper.applyAsShort(wrapper.cast(value));
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `char` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToCharIfInstanceOfOrElseGet(Object, Class, ToCharFunction, CharSupplier)
    /// @see #mapToCharIfInstanceOfOrThrow(Object, Class, ToCharFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> char mapToCharIfInstanceOfOrElse(@Nullable Object value, Class<INPUT> type, ToCharFunction<? super INPUT> mapper, char orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsChar(wrapper.cast(value)) : orElse;
    }
    
    ///
    /// Maps the given value to a `char` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToCharIfInstanceOfOrElse(Object, Class, ToCharFunction, char)
    /// @see #mapToCharIfInstanceOfOrThrow(Object, Class, ToCharFunction, Supplier)
    ///
    public static <INPUT> char mapToCharIfInstanceOfOrElseGet(@Nullable Object value, Class<INPUT> type, ToCharFunction<? super INPUT> mapper, CharSupplier orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsChar(wrapper.cast(value)) : orElse.getAsChar();
    }
    
    ///
    /// Maps the given value to a `char` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param type      The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not an instance of the given type.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not an instance of the given type.
    ///
    /// @see #mapToCharIfInstanceOfOrElse(Object, Class, ToCharFunction, char)
    /// @see #mapToCharIfInstanceOfOrElseGet(Object, Class, ToCharFunction, CharSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> char mapToCharIfInstanceOfOrThrow(
            @Nullable Object value,
            Class<INPUT> type,
            ToCharFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        if (wrapper.isInstance(value)) {
            return mapper.applyAsChar(wrapper.cast(value));
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to an `int` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToIntIfInstanceOfOrElseGet(Object, Class, ToIntFunction, IntSupplier)
    /// @see #mapToIntIfInstanceOfOrThrow(Object, Class, ToIntFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> int mapToIntIfInstanceOfOrElse(@Nullable Object value, Class<INPUT> type, ToIntFunction<? super INPUT> mapper, int orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsInt(wrapper.cast(value)) : orElse;
    }
    
    ///
    /// Maps the given value to an `int` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToIntIfInstanceOfOrElse(Object, Class, ToIntFunction, int)
    /// @see #mapToIntIfInstanceOfOrThrow(Object, Class, ToIntFunction, Supplier)
    ///
    public static <INPUT> int mapToIntIfInstanceOfOrElseGet(@Nullable Object value, Class<INPUT> type, ToIntFunction<? super INPUT> mapper, IntSupplier orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsInt(wrapper.cast(value)) : orElse.getAsInt();
    }
    
    ///
    /// Maps the given value to an `int` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param type      The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not an instance of the given type.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not an instance of the given type.
    ///
    /// @see #mapToIntIfInstanceOfOrElse(Object, Class, ToIntFunction, int)
    /// @see #mapToIntIfInstanceOfOrElseGet(Object, Class, ToIntFunction, IntSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> int mapToIntIfInstanceOfOrThrow(
            @Nullable Object value,
            Class<INPUT> type,
            ToIntFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        if (wrapper.isInstance(value)) {
            return mapper.applyAsInt(wrapper.cast(value));
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `long` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToLongIfInstanceOfOrElseGet(Object, Class, ToLongFunction, LongSupplier)
    /// @see #mapToLongIfInstanceOfOrThrow(Object, Class, ToLongFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> long mapToLongIfInstanceOfOrElse(@Nullable Object value, Class<INPUT> type, ToLongFunction<? super INPUT> mapper, long orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsLong(wrapper.cast(value)) : orElse;
    }
    
    ///
    /// Maps the given value to a `long` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToLongIfInstanceOfOrElse(Object, Class, ToLongFunction, long)
    /// @see #mapToLongIfInstanceOfOrThrow(Object, Class, ToLongFunction, Supplier)
    ///
    public static <INPUT> long mapToLongIfInstanceOfOrElseGet(@Nullable Object value, Class<INPUT> type, ToLongFunction<? super INPUT> mapper, LongSupplier orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsLong(wrapper.cast(value)) : orElse.getAsLong();
    }
    
    ///
    /// Maps the given value to a `long` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param type      The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not an instance of the given type.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not an instance of the given type.
    ///
    /// @see #mapToLongIfInstanceOfOrElse(Object, Class, ToLongFunction, long)
    /// @see #mapToLongIfInstanceOfOrElseGet(Object, Class, ToLongFunction, LongSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> long mapToLongIfInstanceOfOrThrow(
            @Nullable Object value,
            Class<INPUT> type,
            ToLongFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        if (wrapper.isInstance(value)) {
            return mapper.applyAsLong(wrapper.cast(value));
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `float` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToFloatIfInstanceOfOrElseGet(Object, Class, ToFloatFunction, FloatSupplier)
    /// @see #mapToFloatIfInstanceOfOrThrow(Object, Class, ToFloatFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> float mapToFloatIfInstanceOfOrElse(@Nullable Object value, Class<INPUT> type, ToFloatFunction<? super INPUT> mapper, float orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsFloat(wrapper.cast(value)) : orElse;
    }
    
    ///
    /// Maps the given value to a `float` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToFloatIfInstanceOfOrElse(Object, Class, ToFloatFunction, float)
    /// @see #mapToFloatIfInstanceOfOrThrow(Object, Class, ToFloatFunction, Supplier)
    ///
    public static <INPUT> float mapToFloatIfInstanceOfOrElseGet(@Nullable Object value, Class<INPUT> type, ToFloatFunction<? super INPUT> mapper, FloatSupplier orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsFloat(wrapper.cast(value)) : orElse.getAsFloat();
    }
    
    ///
    /// Maps the given value to a `float` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param type      The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not an instance of the given type.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not an instance of the given type.
    ///
    /// @see #mapToFloatIfInstanceOfOrElse(Object, Class, ToFloatFunction, float)
    /// @see #mapToFloatIfInstanceOfOrElseGet(Object, Class, ToFloatFunction, FloatSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> float mapToFloatIfInstanceOfOrThrow(
            @Nullable Object value,
            Class<INPUT> type,
            ToFloatFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        if (wrapper.isInstance(value)) {
            return mapper.applyAsFloat(wrapper.cast(value));
        }
        
        throw exception.get();
    }
    
    ///
    /// Maps the given value to a `double` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToDoubleIfInstanceOfOrElseGet(Object, Class, ToDoubleFunction, DoubleSupplier)
    /// @see #mapToDoubleIfInstanceOfOrThrow(Object, Class, ToDoubleFunction, Supplier)
    ///
    @Contract("null, _, _, _ -> param4")
    public static <INPUT> double mapToDoubleIfInstanceOfOrElse(@Nullable Object value, Class<INPUT> type, ToDoubleFunction<? super INPUT> mapper, double orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsDouble(wrapper.cast(value)) : orElse;
    }
    
    ///
    /// Maps the given value to a `double` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the value of `orElse` will be returned instead.
    ///
    /// @param value  The value to map.
    /// @param type   The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is not an instance of the given type.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is not an instance of the given type.
    ///
    /// @see #mapToDoubleIfInstanceOfOrElse(Object, Class, ToDoubleFunction, double)
    /// @see #mapToDoubleIfInstanceOfOrThrow(Object, Class, ToDoubleFunction, Supplier)
    ///
    public static <INPUT> double mapToDoubleIfInstanceOfOrElseGet(@Nullable Object value, Class<INPUT> type, ToDoubleFunction<? super INPUT> mapper, DoubleSupplier orElse) {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        return wrapper.isInstance(value) ? mapper.applyAsDouble(wrapper.cast(value)) : orElse.getAsDouble();
    }
    
    ///
    /// Maps the given value to a `double` using the given mapper function if the value is an instance of the given type.
    ///
    /// If the value is not an instance of the given type, the exception of `exception` will be thrown instead.
    ///
    /// @param value     The value to map.
    /// @param type      The type to check against, where a primitive type stands for its wrapper type.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is not an instance of the given type.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is not an instance of the given type.
    ///
    /// @see #mapToDoubleIfInstanceOfOrElse(Object, Class, ToDoubleFunction, double)
    /// @see #mapToDoubleIfInstanceOfOrElseGet(Object, Class, ToDoubleFunction, DoubleSupplier)
    ///
    @Contract("null, _, _, _ -> fail")
    public static <INPUT, EXCEPTION extends Throwable> double mapToDoubleIfInstanceOfOrThrow(
            @Nullable Object value,
            Class<INPUT> type,
            ToDoubleFunction<? super INPUT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        Class<INPUT> wrapper = ReflectionUtils.getWrapperType(type);
        if (wrapper.isInstance(value)) {
            return mapper.applyAsDouble(wrapper.cast(value));
        }
        
        throw exception.get();
    }
}
