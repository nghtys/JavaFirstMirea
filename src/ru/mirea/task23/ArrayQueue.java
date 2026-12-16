package ru.mirea.task23;

public final class ArrayQueue<T> extends AbstractQueue<T> {
    // 0 <= head < elements.length, 0 <= size() <= elements.length.
    // Элемент с номером i хранится по индексу (head + i) % elements.length.
    private Object[] elements = new Object[8];
    private int head;

    @Override
    protected void addLast(T value) {
        if (size() == elements.length) {
            Object[] expanded = new Object[elements.length * 2];
            int right = elements.length - head;
            System.arraycopy(elements, head, expanded, 0, right);
            System.arraycopy(elements, 0, expanded, right, head);
            elements = expanded;
            head = 0;
        }
        elements[(head + size()) % elements.length] = value;
    }

    @Override
    @SuppressWarnings("unchecked")
    protected T first() {
        return (T) elements[head];
    }

    @Override
    protected void removeFirst() {
        elements[head] = null;
        head = (head + 1) % elements.length;
    }
}
