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
}
