package ru.mirea.task20;

import java.io.Serializable;

public final class GenericTriple<T extends Comparable<? super T>, V extends Animal & Serializable, K> {
    private final T first;
    private final V second;
    private final K third;

    public GenericTriple(T first, V second, K third) {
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

    public void printClassNames() {
        System.out.println(typeName(first));
        System.out.println(typeName(second));
        System.out.println(typeName(third));
    }

    private static String typeName(Object value) {
        return value == null ? "null" : value.getClass().getName();
    }
}
