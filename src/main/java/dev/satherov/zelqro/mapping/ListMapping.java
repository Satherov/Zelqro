package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;

///
/// Maps the elements of a collection to a list or a map of new values.
///
@UtilityClass
public class ListMapping {
    
    // ========== MAP ==========
    
    ///
    /// Maps every element of the given collection to a new value using the given mapper function.
    ///
    /// @param value  The collection whose elements to map.
    /// @param mapper The mapper function.
    ///
    /// @return A new unmodifiable list holding the mapped elements in encounter order.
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
    public static <INPUT extends @Nullable Object, RESULT> List<@Nullable RESULT> mapEach(Collection<INPUT> value, Function<? super INPUT, ? extends @Nullable RESULT> mapper) {
        List<@Nullable RESULT> result = new ArrayList<>(value.size());
        for (INPUT element : value) {
            result.add(mapper.apply(element));
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every element of the given collection to a new value using the given mapper function.
    ///
    /// @param value  The collection whose elements to map.
    /// @param mapper The mapper function.
    ///
    /// @return A new unmodifiable list holding the mapped elements in encounter order.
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
    public static <INPUT extends @Nullable Object, RESULT> List<RESULT> mapEachNonNull(Collection<INPUT> value, Function<? super INPUT, ? extends RESULT> mapper) {
        List<RESULT> result = new ArrayList<>(value.size());
        for (INPUT element : value) {
            result.add(Objects.requireNonNull(mapper.apply(element), "Mapper function must not return null"));
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every element of the given collection to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// @param value     The collection whose elements to map.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return A new unmodifiable list holding the mapped elements in encounter order.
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
    public static <INPUT extends @Nullable Object, RESULT> List<@Nullable RESULT> mapEachIf(
            Collection<INPUT> value,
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
    /// Maps every element of the given collection to a new value using the given mapper function if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// @param value     The collection whose elements to map.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return A new unmodifiable list holding the mapped elements in encounter order.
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
    public static <INPUT extends @Nullable Object, RESULT> List<RESULT> mapEachNonNullIf(
            Collection<INPUT> value,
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
    /// Maps every element of the given collection to a new value using the given mapper function.
    ///
    /// The factory should return an empty, modifiable list.
    /// The result is that list, with its own order and its own handling of `null` elements.
    ///
    /// @param value   The collection whose elements to map.
    /// @param factory The factory of the result list, called with the size of the given collection.
    /// @param mapper  The mapper function.
    ///
    /// @return The list from the factory, holding the mapped elements.
    ///
    /// @see #mapEach(Collection, Function)
    /// @see #mapEachNonNull(Collection, Function)
    /// @see #mapEachIf(Collection, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, Predicate, Function)
    /// @see #mapEachNonNull(Collection, IntFunction, Function)
    /// @see #mapEachIf(Collection, IntFunction, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends List<@Nullable RESULT>> COLLECTION mapEach(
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
    /// The factory should return an empty, modifiable list.
    /// The result is that list, with its own order and its own handling of `null` elements.
    ///
    /// @param value   The collection whose elements to map.
    /// @param factory The factory of the result list, called with the size of the given collection.
    /// @param mapper  The mapper function.
    ///
    /// @return The list from the factory, holding the mapped elements.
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
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends List<RESULT>> COLLECTION mapEachNonNull(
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
    ///
    /// The factory should return an empty, modifiable list.
    /// The result is that list, with its own order and its own handling of `null` elements.
    ///
    /// @param value     The collection whose elements to map.
    /// @param factory   The factory of the result list, called with the size of the given collection.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return The list from the factory, holding the mapped elements.
    ///
    /// @see #mapEach(Collection, Function)
    /// @see #mapEachNonNull(Collection, Function)
    /// @see #mapEachIf(Collection, Predicate, Function)
    /// @see #mapEachNonNullIf(Collection, Predicate, Function)
    /// @see #mapEach(Collection, IntFunction, Function)
    /// @see #mapEachNonNull(Collection, IntFunction, Function)
    /// @see #mapEachNonNullIf(Collection, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends List<@Nullable RESULT>> COLLECTION mapEachIf(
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
    ///
    /// The factory should return an empty, modifiable list.
    /// The result is that list, with its own order and its own handling of `null` elements.
    ///
    /// @param value     The collection whose elements to map.
    /// @param factory   The factory of the result list, called with the size of the given collection.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return The list from the factory, holding the mapped elements.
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
    public static <INPUT extends @Nullable Object, RESULT, COLLECTION extends List<RESULT>> COLLECTION mapEachNonNullIf(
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
    /// Maps every element of the given collection to a collection using the given mapper function and adds all of its elements to one list.
    ///
    /// @param value  The collection whose elements to map.
    /// @param mapper The mapper function.
    ///
    /// @return A new unmodifiable list holding the elements of the mapped collections in encounter order.
    ///
    /// @see #flatMapEachIf(Collection, Predicate, Function)
    /// @see #flatMapEach(Collection, IntFunction, Function)
    /// @see #flatMapEachIf(Collection, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT extends @Nullable Object> List<RESULT> flatMapEach(
            Collection<INPUT> value,
            Function<? super INPUT, ? extends Collection<? extends RESULT>> mapper
    ) {
        List<RESULT> result = new ArrayList<>();
        for (INPUT element : value) {
            result.addAll(mapper.apply(element));
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every element of the given collection to a collection using the given mapper function if the predicate returns `true` for it and adds all of its elements to one list.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// @param value     The collection whose elements to map.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return A new unmodifiable list holding the elements of the mapped collections in encounter order.
    ///
    /// @see #flatMapEach(Collection, Function)
    /// @see #flatMapEach(Collection, IntFunction, Function)
    /// @see #flatMapEachIf(Collection, IntFunction, Predicate, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, RESULT extends @Nullable Object> List<RESULT> flatMapEachIf(
            Collection<INPUT> value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends Collection<? extends RESULT>> mapper
    ) {
        List<RESULT> result = new ArrayList<>();
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.addAll(mapper.apply(element));
            }
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every element of the given collection to a collection using the given mapper function and adds all of its elements to one list.
    ///
    /// The factory should return an empty, modifiable list.
    /// The result is that list, with its own order and its own handling of `null` elements.
    ///
    /// @param value   The collection whose elements to map.
    /// @param factory The factory of the result list, called with the size of the given collection.
    /// @param mapper  The mapper function.
    ///
    /// @return The list from the factory, holding the elements of the mapped collections.
    ///
    /// @see #flatMapEach(Collection, Function)
    /// @see #flatMapEachIf(Collection, Predicate, Function)
    /// @see #flatMapEachIf(Collection, IntFunction, Predicate, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT extends @Nullable Object, COLLECTION extends List<RESULT>> COLLECTION flatMapEach(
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
    /// Maps every element of the given collection to a collection using the given mapper function if the predicate returns `true` for it and adds all of its elements to one list.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// The factory should return an empty, modifiable list.
    /// The result is that list, with its own order and its own handling of `null` elements.
    ///
    /// @param value     The collection whose elements to map.
    /// @param factory   The factory of the result list, called with the size of the given collection.
    /// @param predicate The predicate to check against, called once per element in encounter order and before the mapper function is called on that element.
    /// @param mapper    The mapper function.
    ///
    /// @return The list from the factory, holding the elements of the mapped collections.
    ///
    /// @see #flatMapEach(Collection, Function)
    /// @see #flatMapEachIf(Collection, Predicate, Function)
    /// @see #flatMapEach(Collection, IntFunction, Function)
    ///
    public static <INPUT extends @Nullable Object, RESULT extends @Nullable Object, COLLECTION extends List<RESULT>> COLLECTION flatMapEachIf(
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
    
    // ========== TO MAP ==========
    
    ///
    /// Maps every element of the given collection to a new key and a new value using the given mapper functions.
    ///
    /// If two or more elements map to the same new key, the last of their values will stay at the position of the first element that produced it.
    ///
    /// @param value       The collection whose elements to map.
    /// @param keyMapper   The mapper function of the keys.
    /// @param valueMapper The mapper function of the values.
    ///
    /// @return A new unmodifiable map holding the mapped keys and values.
    ///
    /// @see #mapEachToMapNonNull(Collection, Function, Function)
    /// @see #mapEachToMapIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMap(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapIf(Collection, IntFunction, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, IntFunction, Predicate, Function, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, KEY, VALUE> Map<@Nullable KEY, @Nullable VALUE> mapEachToMap(
            Collection<INPUT> value,
            Function<? super INPUT, ? extends @Nullable KEY> keyMapper,
            Function<? super INPUT, ? extends @Nullable VALUE> valueMapper
    ) {
        Map<@Nullable KEY, @Nullable VALUE> result = new LinkedHashMap<>();
        for (INPUT element : value) {
            result.put(keyMapper.apply(element), valueMapper.apply(element));
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every element of the given collection to a new key and a new value using the given mapper functions.
    ///
    /// If two or more elements map to the same new key, the last of their values will stay at the position of the first element that produced it.
    ///
    /// @param value       The collection whose elements to map.
    /// @param keyMapper   The mapper function of the keys.
    /// @param valueMapper The mapper function of the values.
    ///
    /// @return A new unmodifiable map holding the mapped keys and values.
    ///
    /// @throws NullPointerException If one of the mapper functions returns `null` for any element.
    ///
    /// @see #mapEachToMap(Collection, Function, Function)
    /// @see #mapEachToMapIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMap(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapIf(Collection, IntFunction, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, IntFunction, Predicate, Function, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, KEY, VALUE> Map<KEY, VALUE> mapEachToMapNonNull(
            Collection<INPUT> value,
            Function<? super INPUT, ? extends KEY> keyMapper,
            Function<? super INPUT, ? extends VALUE> valueMapper
    ) {
        Map<KEY, VALUE> result = new LinkedHashMap<>();
        for (INPUT element : value) {
            result.put(
                    Objects.requireNonNull(keyMapper.apply(element), "Mapper function must not return null"),
                    Objects.requireNonNull(valueMapper.apply(element), "Mapper function must not return null")
            );
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every element of the given collection to a new key and a new value using the given mapper functions if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// If two or more elements map to the same new key, the last of their values will stay at the position of the first element that produced it.
    ///
    /// @param value       The collection whose elements to map.
    /// @param predicate   The predicate to check against, called once per element in encounter order and before the mapper functions are called on that element.
    /// @param keyMapper   The mapper function of the keys.
    /// @param valueMapper The mapper function of the values.
    ///
    /// @return A new unmodifiable map holding the mapped keys and values.
    ///
    /// @see #mapEachToMap(Collection, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMap(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapIf(Collection, IntFunction, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, IntFunction, Predicate, Function, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, KEY, VALUE> Map<@Nullable KEY, @Nullable VALUE> mapEachToMapIf(
            Collection<INPUT> value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends @Nullable KEY> keyMapper,
            Function<? super INPUT, ? extends @Nullable VALUE> valueMapper
    ) {
        Map<@Nullable KEY, @Nullable VALUE> result = new LinkedHashMap<>();
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.put(keyMapper.apply(element), valueMapper.apply(element));
            }
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every element of the given collection to a new key and a new value using the given mapper functions if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// If two or more elements map to the same new key, the last of their values will stay at the position of the first element that produced it.
    ///
    /// @param value       The collection whose elements to map.
    /// @param predicate   The predicate to check against, called once per element in encounter order and before the mapper functions are called on that element.
    /// @param keyMapper   The mapper function of the keys.
    /// @param valueMapper The mapper function of the values.
    ///
    /// @return A new unmodifiable map holding the mapped keys and values.
    ///
    /// @throws NullPointerException If one of the mapper functions returns `null` for any element.
    ///
    /// @see #mapEachToMap(Collection, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, Function, Function)
    /// @see #mapEachToMapIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMap(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapIf(Collection, IntFunction, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, IntFunction, Predicate, Function, Function)
    ///
    @Unmodifiable
    public static <INPUT extends @Nullable Object, KEY, VALUE> Map<KEY, VALUE> mapEachToMapNonNullIf(
            Collection<INPUT> value,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends KEY> keyMapper,
            Function<? super INPUT, ? extends VALUE> valueMapper
    ) {
        Map<KEY, VALUE> result = new LinkedHashMap<>();
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.put(
                        Objects.requireNonNull(keyMapper.apply(element), "Mapper function must not return null"),
                        Objects.requireNonNull(valueMapper.apply(element), "Mapper function must not return null")
                );
            }
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every element of the given collection to a new key and a new value using the given mapper functions.
    ///
    /// If two or more elements map to the same new key, the last of their values will stay.
    ///
    /// The factory should return an empty, modifiable map.
    /// The result is that map, with its own order and its own handling of `null` keys and values.
    ///
    /// @param value       The collection whose elements to map.
    /// @param factory     The factory of the result map, called with the size of the given collection.
    /// @param keyMapper   The mapper function of the keys.
    /// @param valueMapper The mapper function of the values.
    ///
    /// @return The map from the factory, holding the mapped keys and values.
    ///
    /// @see #mapEachToMap(Collection, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, Function, Function)
    /// @see #mapEachToMapIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapIf(Collection, IntFunction, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, IntFunction, Predicate, Function, Function)
    ///
    public static <INPUT extends @Nullable Object, KEY, VALUE, MAP extends Map<@Nullable KEY, @Nullable VALUE>> MAP mapEachToMap(
            Collection<INPUT> value,
            IntFunction<MAP> factory,
            Function<? super INPUT, ? extends @Nullable KEY> keyMapper,
            Function<? super INPUT, ? extends @Nullable VALUE> valueMapper
    ) {
        MAP result = factory.apply(value.size());
        for (INPUT element : value) {
            result.put(keyMapper.apply(element), valueMapper.apply(element));
        }
        
        return result;
    }
    
    ///
    /// Maps every element of the given collection to a new key and a new value using the given mapper functions.
    ///
    /// If two or more elements map to the same new key, the last of their values will stay.
    ///
    /// The factory should return an empty, modifiable map.
    /// The result is that map, with its own order and its own handling of `null` keys and values.
    ///
    /// @param value       The collection whose elements to map.
    /// @param factory     The factory of the result map, called with the size of the given collection.
    /// @param keyMapper   The mapper function of the keys.
    /// @param valueMapper The mapper function of the values.
    ///
    /// @return The map from the factory, holding the mapped keys and values.
    ///
    /// @throws NullPointerException If one of the mapper functions returns `null` for any element.
    ///
    /// @see #mapEachToMap(Collection, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, Function, Function)
    /// @see #mapEachToMapIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMap(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapIf(Collection, IntFunction, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, IntFunction, Predicate, Function, Function)
    ///
    public static <INPUT extends @Nullable Object, KEY, VALUE, MAP extends Map<KEY, VALUE>> MAP mapEachToMapNonNull(
            Collection<INPUT> value,
            IntFunction<MAP> factory,
            Function<? super INPUT, ? extends KEY> keyMapper,
            Function<? super INPUT, ? extends VALUE> valueMapper
    ) {
        MAP result = factory.apply(value.size());
        for (INPUT element : value) {
            result.put(
                    Objects.requireNonNull(keyMapper.apply(element), "Mapper function must not return null"),
                    Objects.requireNonNull(valueMapper.apply(element), "Mapper function must not return null")
            );
        }
        
        return result;
    }
    
    ///
    /// Maps every element of the given collection to a new key and a new value using the given mapper functions if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// If two or more elements map to the same new key, the last of their values will stay.
    ///
    /// The factory should return an empty, modifiable map.
    /// The result is that map, with its own order and its own handling of `null` keys and values.
    ///
    /// @param value       The collection whose elements to map.
    /// @param factory     The factory of the result map, called with the size of the given collection.
    /// @param predicate   The predicate to check against, called once per element in encounter order and before the mapper functions are called on that element.
    /// @param keyMapper   The mapper function of the keys.
    /// @param valueMapper The mapper function of the values.
    ///
    /// @return The map from the factory, holding the mapped keys and values.
    ///
    /// @see #mapEachToMap(Collection, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, Function, Function)
    /// @see #mapEachToMapIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMap(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, IntFunction, Predicate, Function, Function)
    ///
    public static <INPUT extends @Nullable Object, KEY, VALUE, MAP extends Map<@Nullable KEY, @Nullable VALUE>> MAP mapEachToMapIf(
            Collection<INPUT> value,
            IntFunction<MAP> factory,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends @Nullable KEY> keyMapper,
            Function<? super INPUT, ? extends @Nullable VALUE> valueMapper
    ) {
        MAP result = factory.apply(value.size());
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.put(keyMapper.apply(element), valueMapper.apply(element));
            }
        }
        
        return result;
    }
    
    ///
    /// Maps every element of the given collection to a new key and a new value using the given mapper functions if the predicate returns `true` for it.
    ///
    /// If the predicate returns `false` for an element, that element will be left out.
    ///
    /// If two or more elements map to the same new key, the last of their values will stay.
    ///
    /// The factory should return an empty, modifiable map.
    /// The result is that map, with its own order and its own handling of `null` keys and values.
    ///
    /// @param value       The collection whose elements to map.
    /// @param factory     The factory of the result map, called with the size of the given collection.
    /// @param predicate   The predicate to check against, called once per element in encounter order and before the mapper functions are called on that element.
    /// @param keyMapper   The mapper function of the keys.
    /// @param valueMapper The mapper function of the values.
    ///
    /// @return The map from the factory, holding the mapped keys and values.
    ///
    /// @throws NullPointerException If one of the mapper functions returns `null` for any element.
    ///
    /// @see #mapEachToMap(Collection, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, Function, Function)
    /// @see #mapEachToMapIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMapNonNullIf(Collection, Predicate, Function, Function)
    /// @see #mapEachToMap(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapNonNull(Collection, IntFunction, Function, Function)
    /// @see #mapEachToMapIf(Collection, IntFunction, Predicate, Function, Function)
    ///
    public static <INPUT extends @Nullable Object, KEY, VALUE, MAP extends Map<KEY, VALUE>> MAP mapEachToMapNonNullIf(
            Collection<INPUT> value,
            IntFunction<MAP> factory,
            Predicate<? super INPUT> predicate,
            Function<? super INPUT, ? extends KEY> keyMapper,
            Function<? super INPUT, ? extends VALUE> valueMapper
    ) {
        MAP result = factory.apply(value.size());
        for (INPUT element : value) {
            if (predicate.test(element)) {
                result.put(
                        Objects.requireNonNull(keyMapper.apply(element), "Mapper function must not return null"),
                        Objects.requireNonNull(valueMapper.apply(element), "Mapper function must not return null")
                );
            }
        }
        
        return result;
    }
}
