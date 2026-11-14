package dev.satherov.zelqro.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

///
/// Checks the lookups between primitive and wrapper classes of [ReflectionUtils].
///
class ReflectionUtilsTest {
    
    private static Stream<Arguments> pairs() {
        return Stream.of(
                Arguments.of(byte.class, Byte.class),
                Arguments.of(short.class, Short.class),
                Arguments.of(int.class, Integer.class),
                Arguments.of(long.class, Long.class),
                Arguments.of(float.class, Float.class),
                Arguments.of(double.class, Double.class),
                Arguments.of(char.class, Character.class),
                Arguments.of(boolean.class, Boolean.class),
                Arguments.of(void.class, Void.class)
        );
    }
    
    @ParameterizedTest
    @MethodSource("pairs")
    void getPrimitiveTypeMapsWrapperToPrimitive(Class<?> primitive, Class<?> wrapper) {
        Assertions.assertEquals(primitive, ReflectionUtils.getPrimitiveType(wrapper));
    }
    
    @ParameterizedTest
    @MethodSource("pairs")
    void getPrimitiveTypeKeepsPrimitive(Class<?> primitive, Class<?> wrapper) {
        Assertions.assertEquals(primitive, ReflectionUtils.getPrimitiveType(primitive));
    }
    
    @ParameterizedTest
    @MethodSource("pairs")
    void getWrapperTypeMapsPrimitiveToWrapper(Class<?> primitive, Class<?> wrapper) {
        Assertions.assertEquals(wrapper, ReflectionUtils.getWrapperType(primitive));
    }
    
    @ParameterizedTest
    @MethodSource("pairs")
    void getWrapperTypeKeepsWrapper(Class<?> primitive, Class<?> wrapper) {
        Assertions.assertEquals(wrapper, ReflectionUtils.getWrapperType(wrapper));
    }
    
    @Test
    void getPrimitiveTypeKeepsString() {
        Assertions.assertEquals(String.class, ReflectionUtils.getPrimitiveType(String.class));
    }
    
    @Test
    void getWrapperTypeKeepsString() {
        Assertions.assertEquals(String.class, ReflectionUtils.getWrapperType(String.class));
    }
    
    @ParameterizedTest
    @ValueSource(classes = { Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, Character.class, Boolean.class, Void.class })
    void isWrapperTypeAcceptsWrappers(Class<?> wrapper) {
        Assertions.assertTrue(ReflectionUtils.isWrapperType(wrapper));
    }
    
    @Test
    void isWrapperTypeRejectsPrimitive() {
        Assertions.assertFalse(ReflectionUtils.isWrapperType(int.class));
    }
    
    @Test
    void isWrapperTypeRejectsString() {
        Assertions.assertFalse(ReflectionUtils.isWrapperType(String.class));
    }
}
