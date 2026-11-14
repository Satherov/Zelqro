package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import dev.satherov.zelqro.function.IntFunction;

import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;

///
/// Maps the elements of sets to new values.
///
@UtilityClass
public class SetMapping {
    
    ///
    /// Maps every element of the given set to a new value using the given mapper function.
    ///
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given set.
    ///
    /// @param value  The set whose elements to map.
    /// @param mapper The mapper function.
    ///
    /// @return A new unmodifiable set holding the mapped elements in encounter order.
    ///
    /// @see #mapEachNonNull(Set, Function)
    /// @see #mapEachIf(Set, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, Predicate, Function)
    /// @see #mapEach(Set, IntFunction, Function)
    /// @see #mapEachNonNull(Set, IntFunction, Function)
    /// @see #mapEachIf(Set, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> Set<@Nullable RESULT> mapEach(Set<INPUT> value, Function<? super INPUT, ? extends @Nullable RESULT> mapper) {
        Set<@Nullable RESULT> result = new LinkedHashSet<>();
        for (INPUT element : value) {
            result.add(mapper.apply(element));
        }
        
        return Collections.unmodifiableSet(result);
    }
    
    ///
    /// Maps every element of the given set to a new value using the given mapper function.
    ///
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given set.
    ///
    /// @param value  The set whose elements to map.
    /// @param mapper The mapper function.
    ///
    /// @return A new unmodifiable set holding the mapped elements in encounter order.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(Set, Function)
    /// @see #mapEachIf(Set, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, Predicate, Function)
    /// @see #mapEach(Set, IntFunction, Function)
    /// @see #mapEachNonNull(Set, IntFunction, Function)
    /// @see #mapEachIf(Set, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> Set<RESULT> mapEachNonNull(Set<INPUT> value, Function<? super INPUT, ? extends RESULT> mapper) {
        Set<RESULT> result = new LinkedHashSet<>();
        for (INPUT element : value) {
            result.add(Objects.requireNonNull(mapper.apply(element), "Mapper function must not return null"));
        }
        
        return Collections.unmodifiableSet(result);
    }
    
    ///
    /// Maps every element of the given set to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given set.
    ///
    /// @param value     The set whose elements to map.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return A new unmodifiable set holding the mapped elements in encounter order.
    ///
    /// @see #mapEach(Set, Function)
    /// @see #mapEachNonNull(Set, Function)
    /// @see #mapEachNonNullIf(Set, Predicate, Function)
    /// @see #mapEach(Set, IntFunction, Function)
    /// @see #mapEachNonNull(Set, IntFunction, Function)
    /// @see #mapEachIf(Set, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> Set<@Nullable RESULT> mapEachIf(
            Set<INPUT> value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends @Nullable RESULT> mapper
    ) {
        Set<@Nullable RESULT> result = new LinkedHashSet<>();
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.add(mapper.apply(element));
            }
        }
        
        return Collections.unmodifiableSet(result);
    }
    
    ///
    /// Maps every element of the given set to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given set.
    ///
    /// @param value     The set whose elements to map.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return A new unmodifiable set holding the mapped elements in encounter order.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(Set, Function)
    /// @see #mapEachNonNull(Set, Function)
    /// @see #mapEachIf(Set, Predicate, Function)
    /// @see #mapEach(Set, IntFunction, Function)
    /// @see #mapEachNonNull(Set, IntFunction, Function)
    /// @see #mapEachIf(Set, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> Set<RESULT> mapEachNonNullIf(
            Set<INPUT> value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends RESULT> mapper
    ) {
        Set<RESULT> result = new LinkedHashSet<>();
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.add(Objects.requireNonNull(mapper.apply(element), "Mapper function must not return null"));
            }
        }
        
        return Collections.unmodifiableSet(result);
    }
    
    ///
    /// Maps every element of the given set to a new value using the given mapper function.
    ///
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given set.
    ///
    /// The factory should return an empty, modifiable set.
    /// The result is that set, with its own order and its own handling of `null` elements.
    ///
    /// @param value   The set whose elements to map.
    /// @param factory The factory of the result set, called with the size of the given set.
    /// @param mapper  The mapper function.
    ///
    /// @return The set from the factory, holding the mapped elements.
    ///
    /// @see #mapEach(Set, Function)
    /// @see #mapEachNonNull(Set, Function)
    /// @see #mapEachIf(Set, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, Predicate, Function)
    /// @see #mapEachNonNull(Set, IntFunction, Function)
    /// @see #mapEachIf(Set, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends Set<@Nullable RESULT>> COLLECTION mapEach(
            Set<INPUT> value,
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
    /// Maps every element of the given set to a new value using the given mapper function.
    ///
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given set.
    ///
    /// The factory should return an empty, modifiable set.
    /// The result is that set, with its own order and its own handling of `null` elements.
    ///
    /// @param value   The set whose elements to map.
    /// @param factory The factory of the result set, called with the size of the given set.
    /// @param mapper  The mapper function.
    ///
    /// @return The set from the factory, holding the mapped elements.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(Set, Function)
    /// @see #mapEachNonNull(Set, Function)
    /// @see #mapEachIf(Set, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, Predicate, Function)
    /// @see #mapEach(Set, IntFunction, Function)
    /// @see #mapEachIf(Set, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends Set<RESULT>> COLLECTION mapEachNonNull(
            Set<INPUT> value,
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
    /// Maps every element of the given set to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given set.
    ///
    /// The factory should return an empty, modifiable set.
    /// The result is that set, with its own order and its own handling of `null` elements.
    ///
    /// @param value     The set whose elements to map.
    /// @param factory   The factory of the result set, called with the size of the given set.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return The set from the factory, holding the mapped elements.
    ///
    /// @see #mapEach(Set, Function)
    /// @see #mapEachNonNull(Set, Function)
    /// @see #mapEachIf(Set, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, Predicate, Function)
    /// @see #mapEach(Set, IntFunction, Function)
    /// @see #mapEachNonNull(Set, IntFunction, Function)
    /// @see #mapEachNonNullIf(Set, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends Set<@Nullable RESULT>> COLLECTION mapEachIf(
            Set<INPUT> value,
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
    /// Maps every element of the given set to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given set.
    ///
    /// The factory should return an empty, modifiable set.
    /// The result is that set, with its own order and its own handling of `null` elements.
    ///
    /// @param value     The set whose elements to map.
    /// @param factory   The factory of the result set, called with the size of the given set.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return The set from the factory, holding the mapped elements.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(Set, Function)
    /// @see #mapEachNonNull(Set, Function)
    /// @see #mapEachIf(Set, Predicate, Function)
    /// @see #mapEachNonNullIf(Set, Predicate, Function)
    /// @see #mapEach(Set, IntFunction, Function)
    /// @see #mapEachNonNull(Set, IntFunction, Function)
    /// @see #mapEachIf(Set, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends Set<RESULT>> COLLECTION mapEachNonNullIf(
            Set<INPUT> value,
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
