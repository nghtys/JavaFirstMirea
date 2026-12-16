package ru.mirea.task21;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public final class ArrayStorage<T> {
    private final T[] elements;

    public ArrayStorage(T[] elements) {
        this.elements = elements.clone();
    }

    public static <T> ArrayStorage<T> fromArray(Object array, Class<T> elementType) {
        if (elementType.isPrimitive()) {
            throw new IllegalArgumentException("Укажите тип-обёртку, например Integer.class для int[]");
        }
        int length = Array.getLength(array);
        // Переданный Class задаёт фактический тип создаваемого массива.
        @SuppressWarnings("unchecked")
        T[] elements = (T[]) Array.newInstance(elementType, length);
        for (int i = 0; i < length; i++) {
            elements[i] = elementType.cast(Array.get(array, i));
        }
        return new ArrayStorage<>(elements);
    }

    public int size() {
        return elements.length;
    }

    public T get(int index) {
        return elements[index];
    }

    public ArrayList<T> toList() {
        return toList(elements);
    }

    public static <T> ArrayList<T> toList(T[] array) {
        return new ArrayList<>(Arrays.asList(array));
    }
}
