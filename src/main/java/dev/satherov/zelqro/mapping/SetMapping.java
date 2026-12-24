package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;

///
/// Maps the elements of a collection to a set of new values.
///
@UtilityClass
public class SetMapping {
    
    // ========== MAP ==========
    
    ///
    /// Maps every element of the given collection to a new value using the given mapper function.
    ///
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given collection.
    ///
    /// @param value  The collection whose elements to map.
    /// @param mapper The mapper function.
    ///
    /// @return A new unmodifiable set holding the mapped elements in encounter order.
    ///
    /// @see #mapEachNonNull(Collection, Function)
    /// @see #mapEachIf(Collection, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, Predicate, Function)
    /// @see #mapEach(Collection, IntFunction, Function)
    /// @see #mapEachNonNull(Collection, IntFunction, Function)
    /// @see #mapEachIf(Collection, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> Set<@Nullable RESULT> mapEach(Collection<INPUT> value, Function<? super INPUT, ? extends @Nullable RESULT> mapper) {
        Set<@Nullable RESULT> result = new LinkedHashSet<>();
        for (INPUT element : value) {
            result.add(mapper.apply(element));
        }
        
        return Collections.unmodifiableSet(result);
    }
    
    ///
    /// Maps every element of the given collection to a new value using the given mapper function.
    ///
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given collection.
    ///
    /// @param value  The collection whose elements to map.
    /// @param mapper The mapper function.
    ///
    /// @return A new unmodifiable set holding the mapped elements in encounter order.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(Collection, Function)
    /// @see #mapEachIf(Collection, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, Predicate, Function)
    /// @see #mapEach(Collection, IntFunction, Function)
    /// @see #mapEachNonNull(Collection, IntFunction, Function)
    /// @see #mapEachIf(Collection, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> Set<RESULT> mapEachNonNull(Collection<INPUT> value, Function<? super INPUT, ? extends RESULT> mapper) {
        Set<RESULT> result = new LinkedHashSet<>();
        for (INPUT element : value) {
            result.add(Objects.requireNonNull(mapper.apply(element), "Mapper function must not return null"));
        }
        
        return Collections.unmodifiableSet(result);
    }
    
    ///
    /// Maps every element of the given collection to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given collection.
    ///
    /// @param value     The collection whose elements to map.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return A new unmodifiable set holding the mapped elements in encounter order.
    ///
    /// @see #mapEach(Collection, Function)
    /// @see #mapEachNonNull(Collection, Function)
    /// @see #mapEachNonNullIf(Collection, Predicate, Function)
    /// @see #mapEach(Collection, IntFunction, Function)
    /// @see #mapEachNonNull(Collection, IntFunction, Function)
    /// @see #mapEachIf(Collection, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> Set<@Nullable RESULT> mapEachIf(
            Collection<INPUT> value,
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
    /// Maps every element of the given collection to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given collection.
    ///
    /// @param value     The collection whose elements to map.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return A new unmodifiable set holding the mapped elements in encounter order.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(Collection, Function)
    /// @see #mapEachNonNull(Collection, Function)
    /// @see #mapEachIf(Collection, Predicate, Function)
    /// @see #mapEach(Collection, IntFunction, Function)
    /// @see #mapEachNonNull(Collection, IntFunction, Function)
    /// @see #mapEachIf(Collection, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT> Set<RESULT> mapEachNonNullIf(
            Collection<INPUT> value,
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
    /// Maps every element of the given collection to a new value using the given mapper function.
    ///
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given collection.
    ///
    /// The factory should return an empty, modifiable set.
    /// The result is that set, with its own order and its own handling of `null` elements.
    ///
    /// @param value   The collection whose elements to map.
    /// @param factory The factory of the result set, called with the size of the given collection.
    /// @param mapper  The mapper function.
    ///
    /// @return The set from the factory, holding the mapped elements.
    ///
    /// @see #mapEach(Collection, Function)
    /// @see #mapEachNonNull(Collection, Function)
    /// @see #mapEachIf(Collection, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, Predicate, Function)
    /// @see #mapEachNonNull(Collection, IntFunction, Function)
    /// @see #mapEachIf(Collection, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends Set<@Nullable RESULT>> COLLECTION mapEach(
            Collection<INPUT> value,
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
    /// Maps every element of the given collection to a new value using the given mapper function.
    ///
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given collection.
    ///
    /// The factory should return an empty, modifiable set.
    /// The result is that set, with its own order and its own handling of `null` elements.
    ///
    /// @param value   The collection whose elements to map.
    /// @param factory The factory of the result set, called with the size of the given collection.
    /// @param mapper  The mapper function.
    ///
    /// @return The set from the factory, holding the mapped elements.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(Collection, Function)
    /// @see #mapEachNonNull(Collection, Function)
    /// @see #mapEachIf(Collection, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, Predicate, Function)
    /// @see #mapEach(Collection, IntFunction, Function)
    /// @see #mapEachIf(Collection, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends Set<RESULT>> COLLECTION mapEachNonNull(
            Collection<INPUT> value,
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
    /// Maps every element of the given collection to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given collection.
    ///
    /// The factory should return an empty, modifiable set.
    /// The result is that set, with its own order and its own handling of `null` elements.
    ///
    /// @param value     The collection whose elements to map.
    /// @param factory   The factory of the result set, called with the size of the given collection.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return The set from the factory, holding the mapped elements.
    ///
    /// @see #mapEach(Collection, Function)
    /// @see #mapEachNonNull(Collection, Function)
    /// @see #mapEachIf(Collection, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, Predicate, Function)
    /// @see #mapEach(Collection, IntFunction, Function)
    /// @see #mapEachNonNull(Collection, IntFunction, Function)
    /// @see #mapEachNonNullIf(Collection, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends Set<@Nullable RESULT>> COLLECTION mapEachIf(
            Collection<INPUT> value,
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
    /// Maps every element of the given collection to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    /// Elements that map to the same value collapse into one, so the result may be smaller than the given collection.
    ///
    /// The factory should return an empty, modifiable set.
    /// The result is that set, with its own order and its own handling of `null` elements.
    ///
    /// @param value     The collection whose elements to map.
    /// @param factory   The factory of the result set, called with the size of the given collection.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return The set from the factory, holding the mapped elements.
    ///
    /// @throws NullPointerException If the mapper function returns `null` for any element.
    ///
    /// @see #mapEach(Collection, Function)
    /// @see #mapEachNonNull(Collection, Function)
    /// @see #mapEachIf(Collection, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, Predicate, Function)
    /// @see #mapEach(Collection, IntFunction, Function)
    /// @see #mapEachNonNull(Collection, IntFunction, Function)
    /// @see #mapEachIf(Collection, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends Set<RESULT>> COLLECTION mapEachNonNullIf(
            Collection<INPUT> value,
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
    
    // ========== FLAT MAP ==========
    
    ///
    /// Maps every element of the given collection to a collection using the given mapper function and adds all of its elements to one set.
    ///
    /// Equal elements collapse into one.
    ///
    /// @param value  The collection whose elements to map.
    /// @param mapper The mapper function.
    ///
    /// @return A new unmodifiable set holding the elements of the mapped collections in encounter order.
    ///
    /// @see #flatMapEachIf(Collection, Predicate, Function)
    /// @see #flatMapEach(Collection, IntFunction, Function)
    /// @see #flatMapEachIf(Collection, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT extends @Nullable Object> Set<RESULT> flatMapEach(
            Collection<INPUT> value,
            Function<? super INPUT, ? extends Collection<? extends RESULT>> mapper
    ) {
        Set<RESULT> result = new LinkedHashSet<>();
        for (INPUT element : value) {
            result.addAll(mapper.apply(element));
        }
        
        return Collections.unmodifiableSet(result);
    }
    
    ///
    /// Maps every element of the given collection to a collection using the given mapper function if the predicate returns `true` for it and adds all of its elements to one set.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    /// Equal elements collapse into one.
    ///
    /// @param value     The collection whose elements to map.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return A new unmodifiable set holding the elements of the mapped collections in encounter order.
    ///
    /// @see #flatMapEach(Collection, Function)
    /// @see #flatMapEach(Collection, IntFunction, Function)
    /// @see #flatMapEachIf(Collection, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT extends @Nullable Object> Set<RESULT> flatMapEachIf(
            Collection<INPUT> value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends Collection<? extends RESULT>> mapper
    ) {
        Set<RESULT> result = new LinkedHashSet<>();
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.addAll(mapper.apply(element));
            }
        }
        
        return Collections.unmodifiableSet(result);
    }
    
    ///
    /// Maps every element of the given collection to a collection using the given mapper function and adds all of its elements to one set.
    ///
    /// Equal elements collapse into one.
    ///
    /// The factory should return an empty, modifiable set.
    /// The result is that set, with its own order and its own handling of `null` elements.
    ///
    /// @param value   The collection whose elements to map.
    /// @param factory The factory of the result set, called with the size of the given collection.
    /// @param mapper  The mapper function.
    ///
    /// @return The set from the factory, holding the elements of the mapped collections.
    ///
    /// @see #flatMapEach(Collection, Function)
    /// @see #flatMapEachIf(Collection, Predicate, Function)
    /// @see #flatMapEachIf(Collection, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT extends @Nullable Object, COLLECTION extends Set<RESULT>> COLLECTION flatMapEach(
            Collection<INPUT> value,
            IntFunction<COLLECTION> factory,
            Function<? super INPUT, ? extends Collection<? extends RESULT>> mapper
    ) {
        COLLECTION result = factory.apply(value.size());
        for (INPUT element : value) {
            result.addAll(mapper.apply(element));
        }
        
        return result;
    }
    
    ///
    /// Maps every element of the given collection to a collection using the given mapper function if the predicate returns `true` for it and adds all of its elements to one set.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    /// Equal elements collapse into one.
    ///
    /// The factory should return an empty, modifiable set.
    /// The result is that set, with its own order and its own handling of `null` elements.
    ///
    /// @param value     The collection whose elements to map.
    /// @param factory   The factory of the result set, called with the size of the given collection.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return The set from the factory, holding the elements of the mapped collections.
    ///
    /// @see #flatMapEach(Collection, Function)
    /// @see #flatMapEachIf(Collection, Predicate, Function)
    /// @see #flatMapEach(Collection, IntFunction, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT extends @Nullable Object, COLLECTION extends Set<RESULT>> COLLECTION flatMapEachIf(
            Collection<INPUT> value,
            IntFunction<COLLECTION> factory,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends Collection<? extends RESULT>> mapper
    ) {
        COLLECTION result = factory.apply(value.size());
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.addAll(mapper.apply(element));
            }
        }
        
        return result;
    }
}
