package dev.satherov.zelqro.mapping;

import lombok.experimental.UtilityClass;

import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.IntFunction;

///
/// Maps the keys, values, or entries of a map to new values.
///
@UtilityClass
public class MapMapping {
    
    ///
    /// Puts the given value into the given map, merged with the value of the key if the map already contains it.
    ///
    private static <KEY extends @Nullable Object, VALUE extends @Nullable Object> void putMerged(Map<KEY, VALUE> result, KEY key, VALUE value, BinaryOperator<VALUE> merger) {
        result.put(key, result.containsKey(key) ? merger.apply(result.get(key), value) : value);
    }
    
    // ========== KEY ==========
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function.
    ///
    /// If two or more keys map to the same new key, the last of their values will stay at the position of the first key that produced it.
    ///
    /// @param value  The map whose keys to map.
    /// @param mapper The mapper function.
    ///
    /// @return An unmodifiable map holding the mapped keys and their values.
    ///
    /// @see #mapEachKeyNonNull(Map, Function)
    /// @see #mapEachKeyIf(Map, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachKey(Map, IntFunction, Function)
    /// @see #mapEachKeyNonNull(Map, IntFunction, Function)
    /// @see #mapEachKeyIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyMerge(Map, Function, BinaryOperator)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<@Nullable RESULT, VALUE> mapEachKey(
            Map<KEY, VALUE> value,
            Function<? super KEY, ? extends @Nullable RESULT> mapper
    ) {
        Map<@Nullable RESULT, VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(mapper.apply(entry.getKey()), entry.getValue());
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function.
    ///
    /// If two or more keys map to the same new key, the last of their values will stay at the position of the first key that produced it.
    ///
    /// @param value  The map whose keys to map.
    /// @param mapper The mapper function.
    ///
    /// @return An unmodifiable map holding the mapped keys and their values.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachKey(Map, Function)
    /// @see #mapEachKeyIf(Map, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachKey(Map, IntFunction, Function)
    /// @see #mapEachKeyNonNull(Map, IntFunction, Function)
    /// @see #mapEachKeyIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyNonNullMerge(Map, Function, BinaryOperator)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<RESULT, VALUE> mapEachKeyNonNull(
            Map<KEY, VALUE> value,
            Function<? super KEY, ? extends RESULT> mapper
    ) {
        Map<RESULT, VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(Objects.requireNonNull(mapper.apply(entry.getKey()), "Mapper function must not return null"), entry.getValue());
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function if the predicate returns `true` for the entry of that key.
    ///
    /// If two or more keys map to the same new key, the last of their values will stay at the position of the first key that produced it.
    ///
    /// @param value     The map whose keys to map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    ///
    /// @return An unmodifiable map holding the mapped keys and their values, of the entries the predicate returns `true` for.
    ///
    /// @see #mapEachKey(Map, Function)
    /// @see #mapEachKeyNonNull(Map, Function)
    /// @see #mapEachKeyNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachKey(Map, IntFunction, Function)
    /// @see #mapEachKeyNonNull(Map, IntFunction, Function)
    /// @see #mapEachKeyIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyIfMerge(Map, BiPredicate, Function, BinaryOperator)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<@Nullable RESULT, VALUE> mapEachKeyIf(
            Map<KEY, VALUE> value,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super KEY, ? extends @Nullable RESULT> mapper
    ) {
        Map<@Nullable RESULT, VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(mapper.apply(entry.getKey()), entry.getValue());
            }
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function if the predicate returns `true` for the entry of that key.
    ///
    /// If two or more keys map to the same new key, the last of their values will stay at the position of the first key that produced it.
    ///
    /// @param value     The map whose keys to map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    ///
    /// @return An unmodifiable map holding the mapped keys and their values, of the entries the predicate returns `true` for.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachKey(Map, Function)
    /// @see #mapEachKeyNonNull(Map, Function)
    /// @see #mapEachKeyIf(Map, BiPredicate, Function)
    /// @see #mapEachKey(Map, IntFunction, Function)
    /// @see #mapEachKeyNonNull(Map, IntFunction, Function)
    /// @see #mapEachKeyIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIfMerge(Map, BiPredicate, Function, BinaryOperator)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<RESULT, VALUE> mapEachKeyNonNullIf(
            Map<KEY, VALUE> value,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super KEY, ? extends RESULT> mapper
    ) {
        Map<RESULT, VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(Objects.requireNonNull(mapper.apply(entry.getKey()), "Mapper function must not return null"), entry.getValue());
            }
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function.
    ///
    /// If two or more keys map to the same new key, the last of their values will stay.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value   The map whose keys to map.
    /// @param factory The factory of the new map.
    /// @param mapper  The mapper function.
    ///
    /// @return The map of the factory, holding the mapped keys and their values.
    ///
    /// @see #mapEachKey(Map, Function)
    /// @see #mapEachKeyNonNull(Map, Function)
    /// @see #mapEachKeyIf(Map, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachKeyNonNull(Map, IntFunction, Function)
    /// @see #mapEachKeyIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyMerge(Map, IntFunction, Function, BinaryOperator)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<@Nullable RESULT, VALUE>> MAP mapEachKey(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            Function<? super KEY, ? extends @Nullable RESULT> mapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(mapper.apply(entry.getKey()), entry.getValue());
        }
        
        return result;
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function.
    ///
    /// If two or more keys map to the same new key, the last of their values will stay.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value   The map whose keys to map.
    /// @param factory The factory of the new map.
    /// @param mapper  The mapper function.
    ///
    /// @return The map of the factory, holding the mapped keys and their values.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachKey(Map, Function)
    /// @see #mapEachKeyNonNull(Map, Function)
    /// @see #mapEachKeyIf(Map, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachKey(Map, IntFunction, Function)
    /// @see #mapEachKeyIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyNonNullMerge(Map, IntFunction, Function, BinaryOperator)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<RESULT, VALUE>> MAP mapEachKeyNonNull(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            Function<? super KEY, ? extends RESULT> mapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(Objects.requireNonNull(mapper.apply(entry.getKey()), "Mapper function must not return null"), entry.getValue());
        }
        
        return result;
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function if the predicate returns `true` for the entry of that key.
    ///
    /// If two or more keys map to the same new key, the last of their values will stay.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value     The map whose keys to map.
    /// @param factory   The factory of the new map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    ///
    /// @return The map of the factory, holding the mapped keys and their values, of the entries the predicate returns `true` for.
    ///
    /// @see #mapEachKey(Map, Function)
    /// @see #mapEachKeyNonNull(Map, Function)
    /// @see #mapEachKeyIf(Map, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachKey(Map, IntFunction, Function)
    /// @see #mapEachKeyNonNull(Map, IntFunction, Function)
    /// @see #mapEachKeyNonNullIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<@Nullable RESULT, VALUE>> MAP mapEachKeyIf(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super KEY, ? extends @Nullable RESULT> mapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(mapper.apply(entry.getKey()), entry.getValue());
            }
        }
        
        return result;
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function if the predicate returns `true` for the entry of that key.
    ///
    /// If two or more keys map to the same new key, the last of their values will stay.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value     The map whose keys to map.
    /// @param factory   The factory of the new map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    ///
    /// @return The map of the factory, holding the mapped keys and their values, of the entries the predicate returns `true` for.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachKey(Map, Function)
    /// @see #mapEachKeyNonNull(Map, Function)
    /// @see #mapEachKeyIf(Map, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachKey(Map, IntFunction, Function)
    /// @see #mapEachKeyNonNull(Map, IntFunction, Function)
    /// @see #mapEachKeyIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachKeyNonNullIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<RESULT, VALUE>> MAP mapEachKeyNonNullIf(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super KEY, ? extends RESULT> mapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(Objects.requireNonNull(mapper.apply(entry.getKey()), "Mapper function must not return null"), entry.getValue());
            }
        }
        
        return result;
    }
    
    // ========== KEY MERGE ==========
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function.
    ///
    /// If two or more keys map to the same new key, their values will be merged in encounter order, at the position of the first key that produced it.
    ///
    /// @param value  The map whose keys to map.
    /// @param mapper The mapper function.
    /// @param merger The merge function, called with the value already present and the value to add.
    ///
    /// @return An unmodifiable map holding the mapped keys and their values.
    ///
    /// @see #mapEachKeyNonNullMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKey(Map, Function)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<@Nullable RESULT, VALUE> mapEachKeyMerge(
            Map<KEY, VALUE> value,
            Function<? super KEY, ? extends @Nullable RESULT> mapper,
            BinaryOperator<VALUE> merger
    ) {
        Map<@Nullable RESULT, VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            MapMapping.putMerged(result, mapper.apply(entry.getKey()), entry.getValue(), merger);
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function.
    ///
    /// If two or more keys map to the same new key, their values will be merged in encounter order, at the position of the first key that produced it.
    ///
    /// @param value  The map whose keys to map.
    /// @param mapper The mapper function.
    /// @param merger The merge function, called with the value already present and the value to add.
    ///
    /// @return An unmodifiable map holding the mapped keys and their values.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachKeyMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNull(Map, Function)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<RESULT, VALUE> mapEachKeyNonNullMerge(
            Map<KEY, VALUE> value,
            Function<? super KEY, ? extends RESULT> mapper,
            BinaryOperator<VALUE> merger
    ) {
        Map<RESULT, VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            MapMapping.putMerged(result, Objects.requireNonNull(mapper.apply(entry.getKey()), "Mapper function must not return null"), entry.getValue(), merger);
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function if the predicate returns `true` for the entry of that key.
    ///
    /// If two or more keys map to the same new key, their values will be merged in encounter order, at the position of the first key that produced it.
    ///
    /// @param value     The map whose keys to map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    /// @param merger    The merge function, called with the value already present and the value to add.
    ///
    /// @return An unmodifiable map holding the mapped keys and their values, of the entries the predicate returns `true` for.
    ///
    /// @see #mapEachKeyMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyIf(Map, BiPredicate, Function)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<@Nullable RESULT, VALUE> mapEachKeyIfMerge(
            Map<KEY, VALUE> value,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super KEY, ? extends @Nullable RESULT> mapper,
            BinaryOperator<VALUE> merger
    ) {
        Map<@Nullable RESULT, VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                MapMapping.putMerged(result, mapper.apply(entry.getKey()), entry.getValue(), merger);
            }
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function if the predicate returns `true` for the entry of that key.
    ///
    /// If two or more keys map to the same new key, their values will be merged in encounter order, at the position of the first key that produced it.
    ///
    /// @param value     The map whose keys to map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    /// @param merger    The merge function, called with the value already present and the value to add.
    ///
    /// @return An unmodifiable map holding the mapped keys and their values, of the entries the predicate returns `true` for.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachKeyMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIf(Map, BiPredicate, Function)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<RESULT, VALUE> mapEachKeyNonNullIfMerge(
            Map<KEY, VALUE> value,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super KEY, ? extends RESULT> mapper,
            BinaryOperator<VALUE> merger
    ) {
        Map<RESULT, VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                MapMapping.putMerged(result, Objects.requireNonNull(mapper.apply(entry.getKey()), "Mapper function must not return null"), entry.getValue(), merger);
            }
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function.
    ///
    /// If two or more keys map to the same new key, their values will be merged in encounter order.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value   The map whose keys to map.
    /// @param factory The factory of the new map.
    /// @param mapper  The mapper function.
    /// @param merger  The merge function, called with the value already present and the value to add.
    ///
    /// @return The map of the factory, holding the mapped keys and their values.
    ///
    /// @see #mapEachKeyMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKey(Map, IntFunction, Function)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<@Nullable RESULT, VALUE>> MAP mapEachKeyMerge(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            Function<? super KEY, ? extends @Nullable RESULT> mapper,
            BinaryOperator<VALUE> merger
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            MapMapping.putMerged(result, mapper.apply(entry.getKey()), entry.getValue(), merger);
        }
        
        return result;
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function.
    ///
    /// If two or more keys map to the same new key, their values will be merged in encounter order.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value   The map whose keys to map.
    /// @param factory The factory of the new map.
    /// @param mapper  The mapper function.
    /// @param merger  The merge function, called with the value already present and the value to add.
    ///
    /// @return The map of the factory, holding the mapped keys and their values.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachKeyMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNull(Map, IntFunction, Function)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<RESULT, VALUE>> MAP mapEachKeyNonNullMerge(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            Function<? super KEY, ? extends RESULT> mapper,
            BinaryOperator<VALUE> merger
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            MapMapping.putMerged(result, Objects.requireNonNull(mapper.apply(entry.getKey()), "Mapper function must not return null"), entry.getValue(), merger);
        }
        
        return result;
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function if the predicate returns `true` for the entry of that key.
    ///
    /// If two or more keys map to the same new key, their values will be merged in encounter order.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value     The map whose keys to map.
    /// @param factory   The factory of the new map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    /// @param merger    The merge function, called with the value already present and the value to add.
    ///
    /// @return The map of the factory, holding the mapped keys and their values, of the entries the predicate returns `true` for.
    ///
    /// @see #mapEachKeyMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyIf(Map, IntFunction, BiPredicate, Function)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<@Nullable RESULT, VALUE>> MAP mapEachKeyIfMerge(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super KEY, ? extends @Nullable RESULT> mapper,
            BinaryOperator<VALUE> merger
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                MapMapping.putMerged(result, mapper.apply(entry.getKey()), entry.getValue(), merger);
            }
        }
        
        return result;
    }
    
    ///
    /// Maps every key of the given map to a new key using the given mapper function if the predicate returns `true` for the entry of that key.
    ///
    /// If two or more keys map to the same new key, their values will be merged in encounter order.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value     The map whose keys to map.
    /// @param factory   The factory of the new map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    /// @param merger    The merge function, called with the value already present and the value to add.
    ///
    /// @return The map of the factory, holding the mapped keys and their values, of the entries the predicate returns `true` for.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachKeyMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIfMerge(Map, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullMerge(Map, IntFunction, Function, BinaryOperator)
    /// @see #mapEachKeyIfMerge(Map, IntFunction, BiPredicate, Function, BinaryOperator)
    /// @see #mapEachKeyNonNullIf(Map, IntFunction, BiPredicate, Function)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<RESULT, VALUE>> MAP mapEachKeyNonNullIfMerge(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super KEY, ? extends RESULT> mapper,
            BinaryOperator<VALUE> merger
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                MapMapping.putMerged(result, Objects.requireNonNull(mapper.apply(entry.getKey()), "Mapper function must not return null"), entry.getValue(), merger);
            }
        }
        
        return result;
    }
    
    // ========== VALUE ==========
    
    ///
    /// Maps every value of the given map to a new value using the given mapper function.
    ///
    /// @param value  The map whose values to map.
    /// @param mapper The mapper function.
    ///
    /// @return An unmodifiable map holding the keys and their mapped values.
    ///
    /// @see #mapEachValueNonNull(Map, Function)
    /// @see #mapEachValueIf(Map, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachValue(Map, IntFunction, Function)
    /// @see #mapEachValueNonNull(Map, IntFunction, Function)
    /// @see #mapEachValueIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, IntFunction, BiPredicate, Function)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<KEY, @Nullable RESULT> mapEachValue(
            Map<KEY, VALUE> value,
            Function<? super VALUE, ? extends @Nullable RESULT> mapper
    ) {
        Map<KEY, @Nullable RESULT> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(entry.getKey(), mapper.apply(entry.getValue()));
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every value of the given map to a new value using the given mapper function.
    ///
    /// @param value  The map whose values to map.
    /// @param mapper The mapper function.
    ///
    /// @return An unmodifiable map holding the keys and their mapped values.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachValue(Map, Function)
    /// @see #mapEachValueIf(Map, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachValue(Map, IntFunction, Function)
    /// @see #mapEachValueNonNull(Map, IntFunction, Function)
    /// @see #mapEachValueIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, IntFunction, BiPredicate, Function)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<KEY, RESULT> mapEachValueNonNull(
            Map<KEY, VALUE> value,
            Function<? super VALUE, ? extends RESULT> mapper
    ) {
        Map<KEY, RESULT> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(entry.getKey(), Objects.requireNonNull(mapper.apply(entry.getValue()), "Mapper function must not return null"));
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every value of the given map to a new value using the given mapper function if the predicate returns `true` for the entry of that value.
    ///
    /// @param value     The map whose values to map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    ///
    /// @return An unmodifiable map holding the keys and their mapped values, of the entries the predicate returns `true` for.
    ///
    /// @see #mapEachValue(Map, Function)
    /// @see #mapEachValueNonNull(Map, Function)
    /// @see #mapEachValueNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachValue(Map, IntFunction, Function)
    /// @see #mapEachValueNonNull(Map, IntFunction, Function)
    /// @see #mapEachValueIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, IntFunction, BiPredicate, Function)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<KEY, @Nullable RESULT> mapEachValueIf(
            Map<KEY, VALUE> value,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super VALUE, ? extends @Nullable RESULT> mapper
    ) {
        Map<KEY, @Nullable RESULT> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(entry.getKey(), mapper.apply(entry.getValue()));
            }
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every value of the given map to a new value using the given mapper function if the predicate returns `true` for the entry of that value.
    ///
    /// @param value     The map whose values to map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    ///
    /// @return An unmodifiable map holding the keys and their mapped values, of the entries the predicate returns `true` for.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachValue(Map, Function)
    /// @see #mapEachValueNonNull(Map, Function)
    /// @see #mapEachValueIf(Map, BiPredicate, Function)
    /// @see #mapEachValue(Map, IntFunction, Function)
    /// @see #mapEachValueNonNull(Map, IntFunction, Function)
    /// @see #mapEachValueIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, IntFunction, BiPredicate, Function)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> Map<KEY, RESULT> mapEachValueNonNullIf(
            Map<KEY, VALUE> value,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super VALUE, ? extends RESULT> mapper
    ) {
        Map<KEY, RESULT> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(entry.getKey(), Objects.requireNonNull(mapper.apply(entry.getValue()), "Mapper function must not return null"));
            }
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every value of the given map to a new value using the given mapper function.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value   The map whose values to map.
    /// @param factory The factory of the new map.
    /// @param mapper  The mapper function.
    ///
    /// @return The map of the factory, holding the keys and their mapped values.
    ///
    /// @see #mapEachValue(Map, Function)
    /// @see #mapEachValueNonNull(Map, Function)
    /// @see #mapEachValueIf(Map, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachValueNonNull(Map, IntFunction, Function)
    /// @see #mapEachValueIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, IntFunction, BiPredicate, Function)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<KEY, @Nullable RESULT>> MAP mapEachValue(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            Function<? super VALUE, ? extends @Nullable RESULT> mapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(entry.getKey(), mapper.apply(entry.getValue()));
        }
        
        return result;
    }
    
    ///
    /// Maps every value of the given map to a new value using the given mapper function.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value   The map whose values to map.
    /// @param factory The factory of the new map.
    /// @param mapper  The mapper function.
    ///
    /// @return The map of the factory, holding the keys and their mapped values.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachValue(Map, Function)
    /// @see #mapEachValueNonNull(Map, Function)
    /// @see #mapEachValueIf(Map, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachValue(Map, IntFunction, Function)
    /// @see #mapEachValueIf(Map, IntFunction, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, IntFunction, BiPredicate, Function)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<KEY, RESULT>> MAP mapEachValueNonNull(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            Function<? super VALUE, ? extends RESULT> mapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(entry.getKey(), Objects.requireNonNull(mapper.apply(entry.getValue()), "Mapper function must not return null"));
        }
        
        return result;
    }
    
    ///
    /// Maps every value of the given map to a new value using the given mapper function if the predicate returns `true` for the entry of that value.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value     The map whose values to map.
    /// @param factory   The factory of the new map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    ///
    /// @return The map of the factory, holding the keys and their mapped values, of the entries the predicate returns `true` for.
    ///
    /// @see #mapEachValue(Map, Function)
    /// @see #mapEachValueNonNull(Map, Function)
    /// @see #mapEachValueIf(Map, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachValue(Map, IntFunction, Function)
    /// @see #mapEachValueNonNull(Map, IntFunction, Function)
    /// @see #mapEachValueNonNullIf(Map, IntFunction, BiPredicate, Function)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<KEY, @Nullable RESULT>> MAP mapEachValueIf(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super VALUE, ? extends @Nullable RESULT> mapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(entry.getKey(), mapper.apply(entry.getValue()));
            }
        }
        
        return result;
    }
    
    ///
    /// Maps every value of the given map to a new value using the given mapper function if the predicate returns `true` for the entry of that value.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value     The map whose values to map.
    /// @param factory   The factory of the new map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function.
    ///
    /// @return The map of the factory, holding the keys and their mapped values, of the entries the predicate returns `true` for.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachValue(Map, Function)
    /// @see #mapEachValueNonNull(Map, Function)
    /// @see #mapEachValueIf(Map, BiPredicate, Function)
    /// @see #mapEachValueNonNullIf(Map, BiPredicate, Function)
    /// @see #mapEachValue(Map, IntFunction, Function)
    /// @see #mapEachValueNonNull(Map, IntFunction, Function)
    /// @see #mapEachValueIf(Map, IntFunction, BiPredicate, Function)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, MAP extends Map<KEY, RESULT>> MAP mapEachValueNonNullIf(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            Function<? super VALUE, ? extends RESULT> mapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(entry.getKey(), Objects.requireNonNull(mapper.apply(entry.getValue()), "Mapper function must not return null"));
            }
        }
        
        return result;
    }
    
    // ========== ENTRY ==========
    
    ///
    /// Maps every entry of the given map to a new value using the given mapper function.
    ///
    /// @param value  The map whose entries to map.
    /// @param mapper The mapper function, called with the key and the value of an entry.
    ///
    /// @return An unmodifiable list holding the mapped entries in encounter order.
    ///
    /// @see #mapEachEntryNonNull(Map, BiFunction)
    /// @see #mapEachEntryIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntry(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryNonNull(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryIf(Map, IntFunction, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, IntFunction, BiPredicate, BiFunction)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> List<@Nullable RESULT> mapEachEntry(
            Map<KEY, VALUE> value,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT> mapper
    ) {
        List<@Nullable RESULT> result = new ArrayList<>(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.add(mapper.apply(entry.getKey(), entry.getValue()));
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every entry of the given map to a new value using the given mapper function.
    ///
    /// @param value  The map whose entries to map.
    /// @param mapper The mapper function, called with the key and the value of an entry.
    ///
    /// @return An unmodifiable list holding the mapped entries in encounter order.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachEntry(Map, BiFunction)
    /// @see #mapEachEntryIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntry(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryNonNull(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryIf(Map, IntFunction, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, IntFunction, BiPredicate, BiFunction)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> List<RESULT> mapEachEntryNonNull(
            Map<KEY, VALUE> value,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT> mapper
    ) {
        List<RESULT> result = new ArrayList<>(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.add(Objects.requireNonNull(mapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null"));
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every entry of the given map to a new value using the given mapper function if the predicate returns `true` for that entry.
    ///
    /// @param value     The map whose entries to map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function, called with the key and the value of an entry.
    ///
    /// @return An unmodifiable list holding the mapped entries the predicate returns `true` for, in encounter order.
    ///
    /// @see #mapEachEntry(Map, BiFunction)
    /// @see #mapEachEntryNonNull(Map, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntry(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryNonNull(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryIf(Map, IntFunction, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, IntFunction, BiPredicate, BiFunction)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> List<@Nullable RESULT> mapEachEntryIf(
            Map<KEY, VALUE> value,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT> mapper
    ) {
        List<@Nullable RESULT> result = new ArrayList<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.add(mapper.apply(entry.getKey(), entry.getValue()));
            }
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every entry of the given map to a new value using the given mapper function if the predicate returns `true` for that entry.
    ///
    /// @param value     The map whose entries to map.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function, called with the key and the value of an entry.
    ///
    /// @return An unmodifiable list holding the mapped entries the predicate returns `true` for, in encounter order.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachEntry(Map, BiFunction)
    /// @see #mapEachEntryNonNull(Map, BiFunction)
    /// @see #mapEachEntryIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntry(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryNonNull(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryIf(Map, IntFunction, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, IntFunction, BiPredicate, BiFunction)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT> List<RESULT> mapEachEntryNonNullIf(
            Map<KEY, VALUE> value,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT> mapper
    ) {
        List<RESULT> result = new ArrayList<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.add(Objects.requireNonNull(mapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null"));
            }
        }
        
        return Collections.unmodifiableList(result);
    }
    
    ///
    /// Maps every entry of the given map to a new value using the given mapper function.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable list.
    /// The result is that list, with its own order and its own tolerance of `null`.
    ///
    /// @param value   The map whose entries to map.
    /// @param factory The factory of the new list.
    /// @param mapper  The mapper function, called with the key and the value of an entry.
    ///
    /// @return The list of the factory, holding the mapped entries.
    ///
    /// @see #mapEachEntry(Map, BiFunction)
    /// @see #mapEachEntryNonNull(Map, BiFunction)
    /// @see #mapEachEntryIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNull(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryIf(Map, IntFunction, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, IntFunction, BiPredicate, BiFunction)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, COLLECTION extends List<@Nullable RESULT>> COLLECTION mapEachEntry(
            Map<KEY, VALUE> value,
            IntFunction<COLLECTION> factory,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT> mapper
    ) {
        COLLECTION result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.add(mapper.apply(entry.getKey(), entry.getValue()));
        }
        
        return result;
    }
    
    ///
    /// Maps every entry of the given map to a new value using the given mapper function.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable list.
    /// The result is that list, with its own order and its own tolerance of `null`.
    ///
    /// @param value   The map whose entries to map.
    /// @param factory The factory of the new list.
    /// @param mapper  The mapper function, called with the key and the value of an entry.
    ///
    /// @return The list of the factory, holding the mapped entries.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachEntry(Map, BiFunction)
    /// @see #mapEachEntryNonNull(Map, BiFunction)
    /// @see #mapEachEntryIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntry(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryIf(Map, IntFunction, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, IntFunction, BiPredicate, BiFunction)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, COLLECTION extends List<RESULT>> COLLECTION mapEachEntryNonNull(
            Map<KEY, VALUE> value,
            IntFunction<COLLECTION> factory,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT> mapper
    ) {
        COLLECTION result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.add(Objects.requireNonNull(mapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null"));
        }
        
        return result;
    }
    
    ///
    /// Maps every entry of the given map to a new value using the given mapper function if the predicate returns `true` for that entry.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable list.
    /// The result is that list, with its own order and its own tolerance of `null`.
    ///
    /// @param value     The map whose entries to map.
    /// @param factory   The factory of the new list.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function, called with the key and the value of an entry.
    ///
    /// @return The list of the factory, holding the mapped entries the predicate returns `true` for.
    ///
    /// @see #mapEachEntry(Map, BiFunction)
    /// @see #mapEachEntryNonNull(Map, BiFunction)
    /// @see #mapEachEntryIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntry(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryNonNull(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, IntFunction, BiPredicate, BiFunction)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, COLLECTION extends List<@Nullable RESULT>> COLLECTION mapEachEntryIf(
            Map<KEY, VALUE> value,
            IntFunction<COLLECTION> factory,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT> mapper
    ) {
        COLLECTION result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.add(mapper.apply(entry.getKey(), entry.getValue()));
            }
        }
        
        return result;
    }
    
    ///
    /// Maps every entry of the given map to a new value using the given mapper function if the predicate returns `true` for that entry.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable list.
    /// The result is that list, with its own order and its own tolerance of `null`.
    ///
    /// @param value     The map whose entries to map.
    /// @param factory   The factory of the new list.
    /// @param predicate The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper function is called on that entry.
    /// @param mapper    The mapper function, called with the key and the value of an entry.
    ///
    /// @return The list of the factory, holding the mapped entries the predicate returns `true` for.
    ///
    /// @throws NullPointerException If the mapper function returns `null`.
    ///
    /// @see #mapEachEntry(Map, BiFunction)
    /// @see #mapEachEntryNonNull(Map, BiFunction)
    /// @see #mapEachEntryIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntryNonNullIf(Map, BiPredicate, BiFunction)
    /// @see #mapEachEntry(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryNonNull(Map, IntFunction, BiFunction)
    /// @see #mapEachEntryIf(Map, IntFunction, BiPredicate, BiFunction)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT, COLLECTION extends List<RESULT>> COLLECTION mapEachEntryNonNullIf(
            Map<KEY, VALUE> value,
            IntFunction<COLLECTION> factory,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT> mapper
    ) {
        COLLECTION result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.add(Objects.requireNonNull(mapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null"));
            }
        }
        
        return result;
    }
    
    // ========== ENTRY TO MAP ==========
    
    ///
    /// Maps every entry of the given map to a new key and a new value using the given mapper functions.
    ///
    /// If two or more entries map to the same new key, the last of their values will stay at the position of the first entry that produced it.
    ///
    /// @param value       The map whose entries to map.
    /// @param keyMapper   The mapper function of the keys, called with the key and the value of an entry.
    /// @param valueMapper The mapper function of the values, called with the key and the value of an entry.
    ///
    /// @return An unmodifiable map holding the mapped keys and values.
    ///
    /// @see #mapEachEntryToMapNonNull(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMap(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT_KEY, RESULT_VALUE> Map<@Nullable RESULT_KEY, @Nullable RESULT_VALUE> mapEachEntryToMap(
            Map<KEY, VALUE> value,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT_KEY> keyMapper,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT_VALUE> valueMapper
    ) {
        Map<@Nullable RESULT_KEY, @Nullable RESULT_VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(keyMapper.apply(entry.getKey(), entry.getValue()), valueMapper.apply(entry.getKey(), entry.getValue()));
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every entry of the given map to a new key and a new value using the given mapper functions.
    ///
    /// If two or more entries map to the same new key, the last of their values will stay at the position of the first entry that produced it.
    ///
    /// @param value       The map whose entries to map.
    /// @param keyMapper   The mapper function of the keys, called with the key and the value of an entry.
    /// @param valueMapper The mapper function of the values, called with the key and the value of an entry.
    ///
    /// @return An unmodifiable map holding the mapped keys and values.
    ///
    /// @throws NullPointerException If one of the mapper functions returns `null`.
    ///
    /// @see #mapEachEntryToMap(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMap(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT_KEY, RESULT_VALUE> Map<RESULT_KEY, RESULT_VALUE> mapEachEntryToMapNonNull(
            Map<KEY, VALUE> value,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT_KEY> keyMapper,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT_VALUE> valueMapper
    ) {
        Map<RESULT_KEY, RESULT_VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(
                    Objects.requireNonNull(keyMapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null"),
                    Objects.requireNonNull(valueMapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null")
            );
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every entry of the given map to a new key and a new value using the given mapper functions if the predicate returns `true` for that entry.
    ///
    /// If two or more entries map to the same new key, the last of their values will stay at the position of the first entry that produced it.
    ///
    /// @param value       The map whose entries to map.
    /// @param predicate   The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper functions are called on that entry.
    /// @param keyMapper   The mapper function of the keys, called with the key and the value of an entry.
    /// @param valueMapper The mapper function of the values, called with the key and the value of an entry.
    ///
    /// @return An unmodifiable map holding the mapped keys and values, of the entries the predicate returns `true` for.
    ///
    /// @see #mapEachEntryToMap(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMap(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT_KEY, RESULT_VALUE> Map<@Nullable RESULT_KEY, @Nullable RESULT_VALUE> mapEachEntryToMapIf(
            Map<KEY, VALUE> value,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT_KEY> keyMapper,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT_VALUE> valueMapper
    ) {
        Map<@Nullable RESULT_KEY, @Nullable RESULT_VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(keyMapper.apply(entry.getKey(), entry.getValue()), valueMapper.apply(entry.getKey(), entry.getValue()));
            }
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every entry of the given map to a new key and a new value using the given mapper functions if the predicate returns `true` for that entry.
    ///
    /// If two or more entries map to the same new key, the last of their values will stay at the position of the first entry that produced it.
    ///
    /// @param value       The map whose entries to map.
    /// @param predicate   The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper functions are called on that entry.
    /// @param keyMapper   The mapper function of the keys, called with the key and the value of an entry.
    /// @param valueMapper The mapper function of the values, called with the key and the value of an entry.
    ///
    /// @return An unmodifiable map holding the mapped keys and values, of the entries the predicate returns `true` for.
    ///
    /// @throws NullPointerException If one of the mapper functions returns `null`.
    ///
    /// @see #mapEachEntryToMap(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMap(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    ///
    @Unmodifiable
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT_KEY, RESULT_VALUE> Map<RESULT_KEY, RESULT_VALUE> mapEachEntryToMapNonNullIf(
            Map<KEY, VALUE> value,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT_KEY> keyMapper,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT_VALUE> valueMapper
    ) {
        Map<RESULT_KEY, RESULT_VALUE> result = new LinkedHashMap<>();
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(
                        Objects.requireNonNull(keyMapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null"),
                        Objects.requireNonNull(valueMapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null")
                );
            }
        }
        
        return Collections.unmodifiableMap(result);
    }
    
    ///
    /// Maps every entry of the given map to a new key and a new value using the given mapper functions.
    ///
    /// If two or more entries map to the same new key, the last of their values will stay.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value       The map whose entries to map.
    /// @param factory     The factory of the new map.
    /// @param keyMapper   The mapper function of the keys, called with the key and the value of an entry.
    /// @param valueMapper The mapper function of the values, called with the key and the value of an entry.
    ///
    /// @return The map of the factory, holding the mapped keys and values.
    ///
    /// @see #mapEachEntryToMap(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT_KEY, RESULT_VALUE, MAP extends Map<@Nullable RESULT_KEY, @Nullable RESULT_VALUE>> MAP mapEachEntryToMap(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT_KEY> keyMapper,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT_VALUE> valueMapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(keyMapper.apply(entry.getKey(), entry.getValue()), valueMapper.apply(entry.getKey(), entry.getValue()));
        }
        
        return result;
    }
    
    ///
    /// Maps every entry of the given map to a new key and a new value using the given mapper functions.
    ///
    /// If two or more entries map to the same new key, the last of their values will stay.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value       The map whose entries to map.
    /// @param factory     The factory of the new map.
    /// @param keyMapper   The mapper function of the keys, called with the key and the value of an entry.
    /// @param valueMapper The mapper function of the values, called with the key and the value of an entry.
    ///
    /// @return The map of the factory, holding the mapped keys and values.
    ///
    /// @throws NullPointerException If one of the mapper functions returns `null`.
    ///
    /// @see #mapEachEntryToMap(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMap(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT_KEY, RESULT_VALUE, MAP extends Map<RESULT_KEY, RESULT_VALUE>> MAP mapEachEntryToMapNonNull(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT_KEY> keyMapper,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT_VALUE> valueMapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            result.put(
                    Objects.requireNonNull(keyMapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null"),
                    Objects.requireNonNull(valueMapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null")
            );
        }
        
        return result;
    }
    
    ///
    /// Maps every entry of the given map to a new key and a new value using the given mapper functions if the predicate returns `true` for that entry.
    ///
    /// If two or more entries map to the same new key, the last of their values will stay.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value       The map whose entries to map.
    /// @param factory     The factory of the new map.
    /// @param predicate   The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper functions are called on that entry.
    /// @param keyMapper   The mapper function of the keys, called with the key and the value of an entry.
    /// @param valueMapper The mapper function of the values, called with the key and the value of an entry.
    ///
    /// @return The map of the factory, holding the mapped keys and values, of the entries the predicate returns `true` for.
    ///
    /// @see #mapEachEntryToMap(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMap(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT_KEY, RESULT_VALUE, MAP extends Map<@Nullable RESULT_KEY, @Nullable RESULT_VALUE>> MAP mapEachEntryToMapIf(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT_KEY> keyMapper,
            BiFunction<? super KEY, ? super VALUE, ? extends @Nullable RESULT_VALUE> valueMapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(keyMapper.apply(entry.getKey(), entry.getValue()), valueMapper.apply(entry.getKey(), entry.getValue()));
            }
        }
        
        return result;
    }
    
    ///
    /// Maps every entry of the given map to a new key and a new value using the given mapper functions if the predicate returns `true` for that entry.
    ///
    /// If two or more entries map to the same new key, the last of their values will stay.
    ///
    /// The factory is called with the size of the given map and must return an empty, modifiable map.
    /// The result is that map, with its own order and its own tolerance of `null`.
    ///
    /// @param value       The map whose entries to map.
    /// @param factory     The factory of the new map.
    /// @param predicate   The predicate to check against, called with the key and the value of each entry in encounter order, before the mapper functions are called on that entry.
    /// @param keyMapper   The mapper function of the keys, called with the key and the value of an entry.
    /// @param valueMapper The mapper function of the values, called with the key and the value of an entry.
    ///
    /// @return The map of the factory, holding the mapped keys and values, of the entries the predicate returns `true` for.
    ///
    /// @throws NullPointerException If one of the mapper functions returns `null`.
    ///
    /// @see #mapEachEntryToMap(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNullIf(Map, BiPredicate, BiFunction, BiFunction)
    /// @see #mapEachEntryToMap(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapNonNull(Map, IntFunction, BiFunction, BiFunction)
    /// @see #mapEachEntryToMapIf(Map, IntFunction, BiPredicate, BiFunction, BiFunction)
    ///
    public static <KEY extends @Nullable Object, VALUE extends @Nullable Object, RESULT_KEY, RESULT_VALUE, MAP extends Map<RESULT_KEY, RESULT_VALUE>> MAP mapEachEntryToMapNonNullIf(
            Map<KEY, VALUE> value,
            IntFunction<MAP> factory,
            BiPredicate<? super KEY, ? super VALUE> predicate,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT_KEY> keyMapper,
            BiFunction<? super KEY, ? super VALUE, ? extends RESULT_VALUE> valueMapper
    ) {
        MAP result = factory.apply(value.size());
        for (Map.Entry<KEY, VALUE> entry : value.entrySet()) {
            if (predicate.test(entry.getKey(), entry.getValue())) {
                result.put(
                        Objects.requireNonNull(keyMapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null"),
                        Objects.requireNonNull(valueMapper.apply(entry.getKey(), entry.getValue()), "Mapper function must not return null")
                );
            }
        }
        
        return result;
    }
}
