package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

///
/// Maps `boolean` values to new values if the value is `true` or `false`.
///
@UtilityClass
public class BooleanMapping {
    
    // ========== CONVERSION ==========
    
    ///
    /// Converts the given `boolean` value to a binary representation.
    ///
    /// @param value The `boolean` value to convert.
    ///
    /// @return `1` if the value is `true`, or `0` if the value is `false`.
    ///
    /// @see #toBipolar(boolean)
    ///
    @Contract(pure = true)
    public static int toBinary(boolean value) {
        return value ? 1 : 0;
    }
    
    ///
    /// Converts the given `boolean` value to a bipolar representation.
    ///
    /// @param value The `boolean` value to convert.
    ///
    /// @return `1` if the value is `true`, or `-1` if the value is `false`.
    ///
    /// @see #toBinary(boolean)
    ///
    @Contract(pure = true)
    public static int toBipolar(boolean value) {
        return value ? 1 : -1;
    }
    
    // ========== TRUE ==========
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `true`.
    ///
    /// Since the supplied value would always be `true`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is `false`.
    ///
    /// @see #mapNonNullIfTrue(boolean, Supplier)
    /// @see #mapIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfTrueOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("false, _ -> null")
    public static <RESULT> @Nullable RESULT mapIfTrue(boolean value, Supplier<? extends @Nullable RESULT> mapper) {
        return value ? mapper.get() : null;
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `true`.
    ///
    /// Since the supplied value would always be `true`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfTrue(boolean, Supplier)
    /// @see #mapIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfTrueOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("false, _ -> null; true, _ -> !null")
    public static <RESULT> @Nullable RESULT mapNonNullIfTrue(boolean value, Supplier<? extends RESULT> mapper) {
        return value ? Objects.requireNonNull(mapper.get(), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `true`.
    ///
    /// If the value is `false`, `orElse` will be returned instead.
    ///
    /// Since the supplied value would always be `true`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `false`.
    ///
    /// @see #mapIfTrue(boolean, Supplier)
    /// @see #mapNonNullIfTrue(boolean, Supplier)
    /// @see #mapNonNullIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfTrueOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("false, _, _ -> param3")
    public static <RESULT> @Nullable RESULT mapIfTrueOrElse(boolean value, Supplier<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return value ? mapper.get() : orElse;
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `true`.
    ///
    /// If the value is `false`, `orElse` will be returned instead.
    ///
    /// Since the supplied value would always be `true`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `false`.
    ///
    /// @return The mapped value, or `orElse` if the value is `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfTrue(boolean, Supplier)
    /// @see #mapNonNullIfTrue(boolean, Supplier)
    /// @see #mapIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfTrueOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("false, _, _ -> param3")
    public static <RESULT> RESULT mapNonNullIfTrueOrElse(boolean value, Supplier<? extends RESULT> mapper, RESULT orElse) {
        return value ?
                Objects.requireNonNull(mapper.get(), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `true`.
    ///
    /// If the value is `false`, the value of `orElse` will be returned instead.
    ///
    /// Since the supplied value would always be `true`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `false`.
    ///
    /// @see #mapIfTrue(boolean, Supplier)
    /// @see #mapNonNullIfTrue(boolean, Supplier)
    /// @see #mapIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfTrueOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrThrow(boolean, Supplier, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfTrueOrElseGet(boolean value, Supplier<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return value ? mapper.get() : orElse.get();
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `true`.
    ///
    /// If the value is `false`, the value of `orElse` will be returned instead.
    ///
    /// Since the supplied value would always be `true`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `false`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `false`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfTrue(boolean, Supplier)
    /// @see #mapNonNullIfTrue(boolean, Supplier)
    /// @see #mapIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfTrueOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrThrow(boolean, Supplier, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfTrueOrElseGet(boolean value, Supplier<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return value ?
                Objects.requireNonNull(mapper.get(), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `true`.
    ///
    /// If the value is `false`, the exception of `exception` will be thrown instead.
    ///
    /// Since the supplied value would always be `true`, the mapper is just a supplier.
    ///
    /// @param value     The `boolean` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `false`.
    ///
    /// @see #mapIfTrue(boolean, Supplier)
    /// @see #mapNonNullIfTrue(boolean, Supplier)
    /// @see #mapIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("false, _, _ -> fail")
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfTrueOrThrow(
            boolean value,
            Supplier<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!value) {
            throw exception.get();
        }
        
        return mapper.get();
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `true`.
    ///
    /// If the value is `false`, the exception of `exception` will be thrown instead.
    ///
    /// Since the supplied value would always be `true`, the mapper is just a supplier.
    ///
    /// @param value     The `boolean` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `false`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is `false`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfTrue(boolean, Supplier)
    /// @see #mapNonNullIfTrue(boolean, Supplier)
    /// @see #mapIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfTrueOrElse(boolean, Supplier, Object)
    /// @see #mapIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfTrueOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfTrueOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("false, _, _ -> fail")
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfTrueOrThrow(
            boolean value,
            Supplier<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (!value) {
            throw exception.get();
        }
        
        return Objects.requireNonNull(mapper.get(), "Mapper function must not return null");
    }
    
    // ========== FALSE ==========
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `false`.
    ///
    /// Since the supplied value would always be `false`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is `true`.
    ///
    /// @see #mapNonNullIfFalse(boolean, Supplier)
    /// @see #mapIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfFalseOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("true, _ -> null")
    public static <RESULT> @Nullable RESULT mapIfFalse(boolean value, Supplier<? extends @Nullable RESULT> mapper) {
        return !value ? mapper.get() : null;
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `false`.
    ///
    /// Since the supplied value would always be `false`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    ///
    /// @return The mapped value, or `null` if the value is `true`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfFalse(boolean, Supplier)
    /// @see #mapIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfFalseOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("true, _ -> null; false, _ -> !null")
    public static <RESULT> @Nullable RESULT mapNonNullIfFalse(boolean value, Supplier<? extends RESULT> mapper) {
        return !value ? Objects.requireNonNull(mapper.get(), "Mapper function must not return null") : null;
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `false`.
    ///
    /// If the value is `true`, `orElse` will be returned instead.
    ///
    /// Since the supplied value would always be `false`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `true`.
    ///
    /// @return The mapped value, or `orElse` if the value is `true`.
    ///
    /// @see #mapIfFalse(boolean, Supplier)
    /// @see #mapNonNullIfFalse(boolean, Supplier)
    /// @see #mapNonNullIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfFalseOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("true, _, _ -> param3")
    public static <RESULT> @Nullable RESULT mapIfFalseOrElse(boolean value, Supplier<? extends @Nullable RESULT> mapper, @Nullable RESULT orElse) {
        return !value ? mapper.get() : orElse;
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `false`.
    ///
    /// If the value is `true`, `orElse` will be returned instead.
    ///
    /// Since the supplied value would always be `false`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The value to return if the value is `true`.
    ///
    /// @return The mapped value, or `orElse` if the value is `true`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` is `null`.
    ///
    /// @see #mapIfFalse(boolean, Supplier)
    /// @see #mapNonNullIfFalse(boolean, Supplier)
    /// @see #mapIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfFalseOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("true, _, _ -> param3")
    public static <RESULT> RESULT mapNonNullIfFalseOrElse(boolean value, Supplier<? extends RESULT> mapper, RESULT orElse) {
        return !value ?
                Objects.requireNonNull(mapper.get(), "Mapper function must not return null") :
                Objects.requireNonNull(orElse);
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `false`.
    ///
    /// If the value is `true`, the value of `orElse` will be returned instead.
    ///
    /// Since the supplied value would always be `false`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `true`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `true`.
    ///
    /// @see #mapIfFalse(boolean, Supplier)
    /// @see #mapNonNullIfFalse(boolean, Supplier)
    /// @see #mapIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfFalseOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrThrow(boolean, Supplier, Supplier)
    ///
    public static <RESULT> @Nullable RESULT mapIfFalseOrElseGet(boolean value, Supplier<? extends @Nullable RESULT> mapper, Supplier<? extends @Nullable RESULT> orElse) {
        return !value ? mapper.get() : orElse.get();
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `false`.
    ///
    /// If the value is `true`, the value of `orElse` will be returned instead.
    ///
    /// Since the supplied value would always be `false`, the mapper is just a supplier.
    ///
    /// @param value  The `boolean` value to map.
    /// @param mapper The mapper function.
    /// @param orElse The supplier of the value to return if the value is `true`.
    ///
    /// @return The mapped value, or the value of `orElse` if the value is `true`.
    ///
    /// @throws NullPointerException If the mapper function returns `null`, or if `orElse` returns `null`.
    ///
    /// @see #mapIfFalse(boolean, Supplier)
    /// @see #mapNonNullIfFalse(boolean, Supplier)
    /// @see #mapIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfFalseOrThrow(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrThrow(boolean, Supplier, Supplier)
    ///
    public static <RESULT> RESULT mapNonNullIfFalseOrElseGet(boolean value, Supplier<? extends RESULT> mapper, Supplier<? extends RESULT> orElse) {
        return !value ?
                Objects.requireNonNull(mapper.get(), "Mapper function must not return null") :
                Objects.requireNonNull(orElse.get());
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `false`.
    ///
    /// If the value is `true`, the exception of `exception` will be thrown instead.
    ///
    /// Since the supplied value would always be `false`, the mapper is just a supplier.
    ///
    /// @param value     The `boolean` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `true`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION If the value is `true`.
    ///
    /// @see #mapIfFalse(boolean, Supplier)
    /// @see #mapNonNullIfFalse(boolean, Supplier)
    /// @see #mapIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("true, _, _ -> fail")
    public static <RESULT, EXCEPTION extends Throwable> @Nullable RESULT mapIfFalseOrThrow(
            boolean value,
            Supplier<? extends @Nullable RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value) {
            throw exception.get();
        }
        
        return mapper.get();
    }
    
    ///
    /// Maps the given `boolean` value to a new value using the given mapper function if the value is `false`.
    ///
    /// If the value is `true`, the exception of `exception` will be thrown instead.
    ///
    /// Since the supplied value would always be `false`, the mapper is just a supplier.
    ///
    /// @param value     The `boolean` value to map.
    /// @param mapper    The mapper function.
    /// @param exception The supplier of the exception to throw if the value is `true`.
    ///
    /// @return The mapped value.
    ///
    /// @throws EXCEPTION            If the value is `true`.
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapIfFalse(boolean, Supplier)
    /// @see #mapNonNullIfFalse(boolean, Supplier)
    /// @see #mapIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapNonNullIfFalseOrElse(boolean, Supplier, Object)
    /// @see #mapIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapNonNullIfFalseOrElseGet(boolean, Supplier, Supplier)
    /// @see #mapIfFalseOrThrow(boolean, Supplier, Supplier)
    ///
    @Contract("true, _, _ -> fail")
    public static <RESULT, EXCEPTION extends Throwable> RESULT mapNonNullIfFalseOrThrow(
            boolean value,
            Supplier<? extends RESULT> mapper,
            Supplier<? extends EXCEPTION> exception
    ) throws EXCEPTION {
        if (value) {
            throw exception.get();
        }
        
        return Objects.requireNonNull(mapper.get(), "Mapper function must not return null");
    }
}
