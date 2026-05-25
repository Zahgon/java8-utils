package com.nitorcreations.collections;

import com.nitorcreations.streams.NCollectors;
import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.IntStream;
import static com.nitorcreations.streams.NCollectors.entriesToMap;
import static com.nitorcreations.streams.NMappers.entryOf;

public final class NMaps {

    private NMaps() {
        /**
         * prevent instantiation
         */
    }

    /**
     * Create a map of an arbitrary amount of map entries. Will throw exception on duplicate keys.
     * @param entries entries to collect to a map
     * @param <K> the key type
     * @param <V> the value type
     * @return the new map
     * @see NCollectors#entriesToMap()
     */
    @SafeVarargs
    public static <K, V> Map<K, V> mapOfEntries(Map.Entry<K, V>... entries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a map with keys mapped to values by the {@code valueFn}. The values are evaluated
     * eagerly and stored immediately.
     *
     * @param keys the keys to map
     * @param valueFn the function mapping keys to values
     * @param <K> type of key
     * @param <V> type of values
     * @return the map
     */
    public static <K, V> Map<K, V> mapping(Set<K> keys, Function<K, V> valueFn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a map of the list of keys and list of values. Values are associated by the index
     * in the list.
     * <p>
     * Will throw exception if sizes differ or either one is {@code null}.
     *
     * @param keys the keys of the map
     * @param values the values of the map
     * @param <K> type of keys
     * @param <V> type of values
     * @return the map containing the entries
     */
    public static <K, V> Map<K, V> mapOfLists(List<K> keys, List<V> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Combine multiple maps to a single one. Will throw exception on duplicate keys.
     * If duplicate values are expected, use {@link #combine(BinaryOperator, Map[])}
     *
     * @param maps the maps to combine
     * @param <K> the key type
     * @param <V> the value type
     * @return the resulting combined map
     */
    public static <K, V> Map<K, V> combine(Map<K, V>... maps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Combine multiple maps to a single one. Uses {@code mergeFn} to cope with duplicate keys.
     *
     * @param maps the maps to combine
     * @param mergeFn the function to combine values on duplicate keys
     * @param <K> the key type
     * @param <V> the value type
     * @return the resulting combined map
     */
    public static <K, V> Map<K, V> combine(BinaryOperator<V> mergeFn, Map<K, V>... maps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Combine multiple maps to a single one. Uses the first encountered value as the value
     * on duplicate keys.
     *
     * @param maps the maps to combine
     * @param <K> the key type
     * @param <V> the value type
     * @return the resulting combined map
     */
    public static <K, V> Map<K, V> combineAndSkip(Map<K, V>... maps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a map with the given values
     * @param k1 key
     * @param v1 value
     * @param <K> type of key
     * @param <V> type of value
     * @return the map
     */
    public static <K, V> Map<K, V> mapOf(K k1, V v1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a map with the given values
     * @param k1 key
     * @param v1 value
     * @param k2 key
     * @param v2 value
     * @param <K> type of key
     * @param <V> type of value
     * @return the map
     */
    public static <K, V> Map<K, V> mapOf(K k1, V v1, K k2, V v2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param k1 key
     * @param v1 value
     * @param k2 key
     * @param v2 value
     * @param k3 key
     * @param v3 value
     * @param <K> key type
     * @param <V> value type
     * @return a map with the values
     */
    public static <K, V> Map<K, V> mapOf(K k1, V v1, K k2, V v2, K k3, V v3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param k1 key
     * @param v1 value
     * @param k2 key
     * @param v2 value
     * @param k3 key
     * @param v3 value
     * @param k4 key
     * @param v4 value
     * @param <K> key type
     * @param <V> value type
     * @return a map with the values
     */
    public static <K, V> Map<K, V> mapOf(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param k1 key
     * @param v1 value
     * @param k2 key
     * @param v2 value
     * @param k3 key
     * @param v3 value
     * @param k4 key
     * @param v4 value
     * @param k5 key
     * @param v5 value
     * @param <K> key type
     * @param <V> value type
     * @return a map with the values
     */
    public static <K, V> Map<K, V> mapOf(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param k1 key
     * @param v1 value
     * @param k2 key
     * @param v2 value
     * @param k3 key
     * @param v3 value
     * @param k4 key
     * @param v4 value
     * @param k5 key
     * @param v5 value
     * @param k6 key
     * @param v6 value
     * @param <K> key type
     * @param <V> value type
     * @return a map with the values
     */
    public static <K, V> Map<K, V> mapOf(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param k1 key
     * @param v1 value
     * @param k2 key
     * @param v2 value
     * @param k3 key
     * @param v3 value
     * @param k4 key
     * @param v4 value
     * @param k5 key
     * @param v5 value
     * @param k6 key
     * @param v6 value
     * @param k7 key
     * @param v7 value
     * @param <K> key type
     * @param <V> value type
     * @return a map with the values
     */
    public static <K, V> Map<K, V> mapOf(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param k1 key
     * @param v1 value
     * @param k2 key
     * @param v2 value
     * @param k3 key
     * @param v3 value
     * @param k4 key
     * @param v4 value
     * @param k5 key
     * @param v5 value
     * @param k6 key
     * @param v6 value
     * @param k7 key
     * @param v7 value
     * @param k8 key
     * @param v8 value
     * @param <K> key type
     * @param <V> value type
     * @return a map with the values
     */
    public static <K, V> Map<K, V> mapOf(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param k1 key
     * @param v1 value
     * @param k2 key
     * @param v2 value
     * @param k3 key
     * @param v3 value
     * @param k4 key
     * @param v4 value
     * @param k5 key
     * @param v5 value
     * @param k6 key
     * @param v6 value
     * @param k7 key
     * @param v7 value
     * @param k8 key
     * @param v8 value
     * @param k9 key
     * @param v9 value
     * @param <K> key type
     * @param <V> value type
     * @return a map with the values
     */
    public static <K, V> Map<K, V> mapOf(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param k1 key
     * @param v1 value
     * @param k2 key
     * @param v2 value
     * @param k3 key
     * @param v3 value
     * @param k4 key
     * @param v4 value
     * @param k5 key
     * @param v5 value
     * @param k6 key
     * @param v6 value
     * @param k7 key
     * @param v7 value
     * @param k8 key
     * @param v8 value
     * @param k9 key
     * @param v9 value
     * @param k10 key
     * @param v10 value
     * @param <K> key type
     * @param <V> value type
     * @return a map with the values
     */
    public static <K, V> Map<K, V> mapOf(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
