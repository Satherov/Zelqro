package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import dev.satherov.zelqro.function.IntFunction;

import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

///
/// Maps the elements of lists to new values.
///
@UtilityClass
public class ListMapping {
    
    ///
    /// Maps every element of the given list to a new value using the given mapper function.
    ///
    /// @param value  The list whose elements to map.
    /// @param mapper The mapper function.
    ///
    /// @return A new unmodifiable list holding the mapped elements in encounter order.
    ///
    /// @see #mapEachNonNull(List, Function)
    /// @see #mapEachIf(List, Predicate, Function)
    /// @see #mapEachNonNullIf(List, Predicate, Function)
    /// @see #mapEach(List, IntFunction, Function)
    /// @see #mapEachNonNull(List, IntFunction, Function)
    /// @see #mapEachIf(List, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(List, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> List<@Nullable RESULT> mapEach(List<INPUT> value, Function<? super INPUT, ? extends @Nullable RESULT> mapper) {
        List<@Nullable RESULT> result = new ArrayList<>(value.size());
        for (INPUT element : value) {
            result.add(mapper.apply(element));
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every element of the given list to a new value using the given mapper function.
    ///
    /// @param value  The list whose elements to map.
    /// @param mapper The mapper function.
    ///
    /// @return A new unmodifiable list holding the mapped elements in encounter order.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(List, Function)
    /// @see #mapEachIf(List, Predicate, Function)
    /// @see #mapEachNonNullIf(List, Predicate, Function)
    /// @see #mapEach(List, IntFunction, Function)
    /// @see #mapEachNonNull(List, IntFunction, Function)
    /// @see #mapEachIf(List, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(List, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> List<RESULT> mapEachNonNull(List<INPUT> value, Function<? super INPUT, ? extends RESULT> mapper) {
        List<RESULT> result = new ArrayList<>(value.size());
        for (INPUT element : value) {
            result.add(Objects.requireNonNull(mapper.apply(element), "Mapper function must not return null"));
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every element of the given list to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// @param value     The list whose elements to map.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return A new unmodifiable list holding the mapped elements in encounter order.
    ///
    /// @see #mapEach(List, Function)
    /// @see #mapEachNonNull(List, Function)
    /// @see #mapEachNonNullIf(List, Predicate, Function)
    /// @see #mapEach(List, IntFunction, Function)
    /// @see #mapEachNonNull(List, IntFunction, Function)
    /// @see #mapEachIf(List, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(List, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> List<@Nullable RESULT> mapEachIf(
            List<INPUT> value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper
    ) {
        List<@Nullable RESULT> result = new ArrayList<>();
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.add(mapper.apply(element));
            }
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every element of the given list to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// @param value     The list whose elements to map.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return A new unmodifiable list holding the mapped elements in encounter order.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(List, Function)
    /// @see #mapEachNonNull(List, Function)
    /// @see #mapEachIf(List, Predicate, Function)
    /// @see #mapEach(List, IntFunction, Function)
    /// @see #mapEachNonNull(List, IntFunction, Function)
    /// @see #mapEachIf(List, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(List, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> List<RESULT> mapEachNonNullIf(
            List<INPUT> value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends RESULT> mapper
    ) {
        List<RESULT> result = new ArrayList<>();
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.add(Objects.requireNonNull(mapper.apply(element), "Mapper function must not return null"));
            }
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every element of the given list to a new value using the given mapper function.
    ///
    /// The factory should return an empty, modifiable list.
    /// The result is that list, with its own order and its own handling of `null` elements.
    ///
    /// @param value   The list whose elements to map.
    /// @param factory The factory of the result list, called with the size of the given list.
    /// @param mapper  The mapper function.
    ///
    /// @return The list from the factory, holding the mapped elements.
    ///
    /// @see #mapEach(List, Function)
    /// @see #mapEachNonNull(List, Function)
    /// @see #mapEachIf(List, Predicate, Function)
    /// @see #mapEachNonNullIf(List, Predicate, Function)
    /// @see #mapEachNonNull(List, IntFunction, Function)
    /// @see #mapEachIf(List, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(List, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends List<@Nullable RESULT>> COLLECTION mapEach(
            List<INPUT> value,
            IntFunction<COLLECTION> factory,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper
    ) {
        COLLECTION result = factory.apply(value.size());
        for (INPUT element : value) {
            result.add(mapper.apply(element));
        }
        
        return result;
    }
    
    ///
    /// Maps every element of the given list to a new value using the given mapper function.
    ///
    /// The factory should return an empty, modifiable list.
    /// The result is that list, with its own order and its own handling of `null` elements.
    ///
    /// @param value   The list whose elements to map.
    /// @param factory The factory of the result list, called with the size of the given list.
    /// @param mapper  The mapper function.
    ///
    /// @return The list from the factory, holding the mapped elements.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(List, Function)
    /// @see #mapEachNonNull(List, Function)
    /// @see #mapEachIf(List, Predicate, Function)
    /// @see #mapEachNonNullIf(List, Predicate, Function)
    /// @see #mapEach(List, IntFunction, Function)
    /// @see #mapEachIf(List, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(List, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends List<RESULT>> COLLECTION mapEachNonNull(
            List<INPUT> value,
            IntFunction<COLLECTION> factory,
            Function<? super INPUT, ? extends RESULT> mapper
    ) {
        COLLECTION result = factory.apply(value.size());
        for (INPUT element : value) {
            result.add(Objects.requireNonNull(mapper.apply(element), "Mapper function must not return null"));
        }
        
        return result;
    }
    
    ///
    /// Maps every element of the given list to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// The factory should return an empty, modifiable list.
    /// The result is that list, with its own order and its own handling of `null` elements.
    ///
    /// @param value     The list whose elements to map.
    /// @param factory   The factory of the result list, called with the size of the given list.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return The list from the factory, holding the mapped elements.
    ///
    /// @see #mapEach(List, Function)
    /// @see #mapEachNonNull(List, Function)
    /// @see #mapEachIf(List, Predicate, Function)
    /// @see #mapEachNonNullIf(List, Predicate, Function)
    /// @see #mapEach(List, IntFunction, Function)
    /// @see #mapEachNonNull(List, IntFunction, Function)
    /// @see #mapEachNonNullIf(List, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends List<@Nullable RESULT>> COLLECTION mapEachIf(
            List<INPUT> value,
            IntFunction<COLLECTION> factory,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper
    ) {
        COLLECTION result = factory.apply(value.size());
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.add(mapper.apply(element));
            }
        }
        
        return result;
    }
    
    ///
    /// Maps every element of the given list to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// The factory should return an empty, modifiable list.
    /// The result is that list, with its own order and its own handling of `null` elements.
    ///
    /// @param value     The list whose elements to map.
    /// @param factory   The factory of the result list, called with the size of the given list.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return The list from the factory, holding the mapped elements.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(List, Function)
    /// @see #mapEachNonNull(List, Function)
    /// @see #mapEachIf(List, Predicate, Function)
    /// @see #mapEachNonNullIf(List, Predicate, Function)
    /// @see #mapEach(List, IntFunction, Function)
    /// @see #mapEachNonNull(List, IntFunction, Function)
    /// @see #mapEachIf(List, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends List<RESULT>> COLLECTION mapEachNonNullIf(
            List<INPUT> value,
            IntFunction<COLLECTION> factory,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends RESULT> mapper
    ) {
        COLLECTION result = factory.apply(value.size());
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.add(Objects.requireNonNull(mapper.apply(element), "Mapper function must not return null"));
            }
        }
        
        return result;
    }
}
