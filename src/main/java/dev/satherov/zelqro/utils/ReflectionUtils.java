package dev.satherov.zelqro.utils;

import lombok.experimental.UtilityClass;

import org.jetbrains.annotations.Contract;

import java.util.Map;
import java.util.stream.Collectors;

///
/// Utility for the primitive classes and their wrapper classes.
///
@UtilityClass
public class ReflectionUtils {
    
    ///
    /// The wrapper class of every primitive class, keyed by the primitive class.
    ///
    private static final Map<Class<?>, Class<?>> WRAPPER_BY_PRIMITIVE = Map.of(
            byte.class, Byte.class,
            short.class, Short.class,
            int.class, Integer.class,
            long.class, Long.class,
            float.class, Float.class,
            double.class, Double.class,
            char.class, Character.class,
            boolean.class, Boolean.class,
            void.class, Void.class
    );
    
    ///
    /// The primitive class of every wrapper class, keyed by the wrapper class.
    ///
    private static final Map<Class<?>, Class<?>> PRIMITIVE_BY_WRAPPER = ReflectionUtils.WRAPPER_BY_PRIMITIVE.entrySet()
            .stream()
            .collect(Collectors.toUnmodifiableMap(Map.Entry::getValue, Map.Entry::getKey));
            
    ///
    /// Gets the primitive type of the given class or returns the given class if it doesn't have one.
    ///
    /// @param clazz The class to get the primitive type of.
    ///
    /// @return The primitive type of the given class, or the given class if it doesn't have one.
    ///
    @Contract(pure = true)
    @SuppressWarnings("unchecked")
    public static <TYPE> Class<TYPE> getPrimitiveType(Class<TYPE> clazz) {
        // The cast is safe, since a primitive class and its wrapper class share one type argument.
        return (Class<TYPE>) ReflectionUtils.PRIMITIVE_BY_WRAPPER.getOrDefault(clazz, clazz);
    }
    
    ///
    /// Gets the wrapper type of the given class or returns the given class if it doesn't have one.
    ///
    /// @param clazz The class to get the wrapper type of.
    ///
    /// @return The wrapper type of the given class, or the given class if it doesn't have one.
    ///
    @Contract(pure = true)
    @SuppressWarnings("unchecked")
    public static <TYPE> Class<TYPE> getWrapperType(Class<TYPE> clazz) {
        // The cast is safe, since a primitive class and its wrapper class share one type argument.
        return (Class<TYPE>) ReflectionUtils.WRAPPER_BY_PRIMITIVE.getOrDefault(clazz, clazz);
    }
    
    ///
    /// @param clazz The class to check.
    ///
    /// @return `true` if the given class is one of the eight wrapper classes or `Void`.
    ///
    @Contract(pure = true)
    public static boolean isWrapperType(Class<?> clazz) {
        return ReflectionUtils.PRIMITIVE_BY_WRAPPER.containsKey(clazz);
    }
}
