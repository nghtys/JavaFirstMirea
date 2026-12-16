package ru.mirea.task20;

import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;

public final class MinMax<T extends Comparable<? super T>> {
    private final T[] values;

    public MinMax(T[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Массив должен содержать хотя бы один элемент");
        }
        this.values = values.clone();
        for (T value : this.values) {
            Objects.requireNonNull(value, "Элементы массива должны быть заданы");
        }
    }

    public T min() {
        return Collections.min(Arrays.asList(values));
    }

    public T max() {
        return Collections.max(Arrays.asList(values));
    }
}
