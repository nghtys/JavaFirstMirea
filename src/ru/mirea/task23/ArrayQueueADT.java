package ru.mirea.task23;

// Каждый экземпляр хранит свою очередь. Предусловие всех операций: queue != null.
// Инвариант массива и условия операций совпадают с ArrayQueue и Queue.
public final class ArrayQueueADT<T> {
    private final ArrayQueue<T> data = new ArrayQueue<>();

    public static <T> void enqueue(ArrayQueueADT<T> queue, T value) {
        queue.data.enqueue(value);
    }

    public static <T> T element(ArrayQueueADT<T> queue) {
        return queue.data.element();
    }

    public static <T> T dequeue(ArrayQueueADT<T> queue) {
        return queue.data.dequeue();
    }

    public static <T> int size(ArrayQueueADT<T> queue) {
        return queue.data.size();
    }

    public static <T> boolean isEmpty(ArrayQueueADT<T> queue) {
        return queue.data.isEmpty();
    }

    public static <T> void clear(ArrayQueueADT<T> queue) {
        queue.data.clear();
    }
}
