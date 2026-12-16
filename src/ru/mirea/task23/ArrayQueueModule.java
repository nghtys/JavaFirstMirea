package ru.mirea.task23;

// Все операции выполняются над одной очередью.
// Инвариант массива и условия операций совпадают с ArrayQueue и Queue.
public final class ArrayQueueModule {
    private static final ArrayQueue<Object> queue = new ArrayQueue<>();

    private ArrayQueueModule() {
    }

    public static void enqueue(Object value) {
        queue.enqueue(value);
    }

    public static Object element() {
        return queue.element();
    }

    public static Object dequeue() {
        return queue.dequeue();
    }

    public static int size() {
        return queue.size();
    }

    public static boolean isEmpty() {
        return queue.isEmpty();
    }

    public static void clear() {
        queue.clear();
    }
}
