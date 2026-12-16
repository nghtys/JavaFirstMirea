package ru.mirea.task21;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public final class Solution<T, V, K> {
    private final T first;
    private final V second;
    private final K third;

    public Solution(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public T getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    public K getThird() {
        return third;
    }

    @SafeVarargs
    public static <T> ArrayList<T> newArrayList(T... values) {
        ArrayList<T> result = new ArrayList<>(values.length);
        for (T value : values) {
            result.add(value);
        }
        return result;
    }

    @SafeVarargs
    public static <T> HashSet<T> newHashSet(T... values) {
        HashSet<T> result = new HashSet<>();
        for (T value : values) {
            result.add(value);
        }
        return result;
    }

    @SafeVarargs
    public static <K, V> HashMap<K, V> newHashMap(Map.Entry<? extends K, ? extends V>... entries) {
        HashMap<K, V> result = new HashMap<>();
        for (Map.Entry<? extends K, ? extends V> entry : entries) {
            result.put(entry.getKey(), entry.getValue());
        }
        return result;
    }
}
