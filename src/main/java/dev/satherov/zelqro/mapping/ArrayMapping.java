package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import dev.satherov.zelqro.function.IntFunction;
import dev.satherov.zelqro.utils.StringUtils;

import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

///
/// Maps the elements of arrays to new values.
///
@UtilityClass
public class ArrayMapping {
    
    ///
    /// Creates an array with the given factory and then checks that it has the given length.
    ///
    private static <ELEMENT extends @Nullable Object> ELEMENT[] createArray(IntFunction<ELEMENT[]> factory, int length) {
        ELEMENT[] array = factory.apply(length);
        if (array.length != length) {
            throw new IllegalArgumentException(StringUtils.format("Factory returned an array of length '%d' instead of '%d'", array.length, length));
        }
        
        return array;
    }
    
    ///
    /// Maps every element of the given array to a new value using the given mapper function.
    ///
    /// @param value   The array whose elements to map.
    /// @param factory The factory of the result array, called with the length of the given array.
    /// @param mapper  The mapper function.
    ///
    /// @return The array from the factory, holding the mapped elements.
    ///
    /// @throws IllegalArgumentException If the array from the factory is not as long as the given array.
    ///
    /// @see #mapEachNonNull(Object[], IntFunction, Function)
    /// @see #mapEachIf(Object[], IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Object[], IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT> @Nullable RESULT[] mapEach(
            INPUT[] value,
            IntFunction<@Nullable RESULT[]> factory,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper
    ) {
        @Nullable RESULT[] result = ArrayMapping.createArray(factory, value.length);
        for (int i = 0; i < value.length; i++) {
            result[i] = mapper.apply(value[i]);
        }
        
        return result;
    }
    
    ///
    /// Maps every element of the given array to a new value using the given mapper function.
    ///
    /// @param value   The array whose elements to map.
    /// @param factory The factory of the result array, called with the length of the given array.
    /// @param mapper  The mapper function.
    ///
    /// @return The array from the factory, holding the mapped elements.
    ///
    /// @throws IllegalArgumentException If the array from the factory is not as long as the given array.
    /// @throws NullPointerException     If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(Object[], IntFunction, Function)
    /// @see #mapEachIf(Object[], IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Object[], IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT> RESULT[] mapEachNonNull(INPUT[] value, IntFunction<RESULT[]> factory, Function<? super INPUT, ? extends RESULT> mapper) {
        RESULT[] result = ArrayMapping.createArray(factory, value.length);
        for (int i = 0; i < value.length; i++) {
            result[i] = Objects.requireNonNull(mapper.apply(value[i]), "Mapper function must not return null");
        }
        
        return result;
    }
    
    ///
    /// Maps every element of the given array to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// @param value     The array whose elements to map.
    /// @param factory   The factory of the result array, called with the number of elements for which the predicate returns `true`.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on any element.
    /// @param mapper    The mapper function.
    ///
    /// @return The array from the factory, holding the mapped elements.
    ///
    /// @throws IllegalArgumentException If the array from the factory is not as long as the number of elements for which the predicate returns `true`.
    ///
    /// @see #mapEach(Object[], IntFunction, Function)
    /// @see #mapEachNonNull(Object[], IntFunction, Function)
    /// @see #mapEachNonNullIf(Object[], IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT> @Nullable RESULT[] mapEachIf(
            INPUT[] value,
            IntFunction<@Nullable RESULT[]> factory,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper
    ) {
        List<INPUT> passing = new ArrayList<>();
        for (INPUT element : value) {
            if (predicate.test(element)) {
                passing.add(element);
            }
        }
        
        @Nullable RESULT[] result = ArrayMapping.createArray(factory, passing.size());
        for (int i = 0; i < result.length; i++) {
            result[i] = mapper.apply(passing.get(i));
        }
        
        return result;
    }
    
    ///
    /// Maps every element of the given array to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// @param value     The array whose elements to map.
    /// @param factory   The factory of the result array, called with the number of elements for which the predicate returns `true`.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on any element.
    /// @param mapper    The mapper function.
    ///
    /// @return The array from the factory, holding the mapped elements.
    ///
    /// @throws IllegalArgumentException If the array from the factory is not as long as the number of elements for which the predicate returns `true`.
    /// @throws NullPointerException     If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(Object[], IntFunction, Function)
    /// @see #mapEachNonNull(Object[], IntFunction, Function)
    /// @see #mapEachIf(Object[], IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT> RESULT[] mapEachNonNullIf(
            INPUT[] value,
            IntFunction<RESULT[]> factory,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends RESULT> mapper
    ) {
        List<INPUT> passing = new ArrayList<>();
        for (INPUT element : value) {
            if (predicate.test(element)) {
                passing.add(element);
            }
        }
        
        RESULT[] result = ArrayMapping.createArray(factory, passing.size());
        for (int i = 0; i < result.length; i++) {
            result[i] = Objects.requireNonNull(mapper.apply(passing.get(i)), "Mapper function must not return null");
        }
        
        return result;
    }
}
