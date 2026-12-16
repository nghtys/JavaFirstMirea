package ru.mirea.task23;

import java.util.NoSuchElementException;
import java.util.Objects;

public abstract class AbstractQueue<T> implements Queue<T> {
    private int size;

    @Override
    public final void enqueue(T value) {
        Objects.requireNonNull(value, "Элемент не может быть null");
        addLast(value);
        size++;
    }

    @Override
    public final T element() {
        if (isEmpty()) {
            throw new NoSuchElementException("Очередь пуста");
        }
        return first();
    }

    @Override
    public final T dequeue() {
        T value = element();
        removeFirst();
        size--;
        return value;
    }

    @Override
    public final int size() {
        return size;
    }

    @Override
    public final boolean isEmpty() {
        return size == 0;
    }

    @Override
    public final void clear() {
        while (!isEmpty()) {
            dequeue();
        }
    }

    protected abstract void addLast(T value);

    protected abstract T first();

    protected abstract void removeFirst();
}
