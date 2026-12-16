package ru.mirea.task23;

import java.util.NoSuchElementException;

public final class QueueTest {
    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Нарушен контракт очереди");
        }
    }

    private static void checkEmpty(Runnable action) {
        try {
            action.run();
            throw new AssertionError("Нет ошибки при обращении к пустой очереди");
        } catch (NoSuchElementException e) {
            check(e.getMessage() != null);
        }
    }

    private static void test(Queue<Integer> queue) {
        check(queue.isEmpty());
        checkEmpty(queue::element);
        checkEmpty(queue::dequeue);
        try {
            queue.enqueue(null);
            throw new AssertionError("Добавлен null");
        } catch (NullPointerException e) {
            check(queue.isEmpty());
        }
        for (int i = 0; i < 8; i++) {
            queue.enqueue(i);
        }
        for (int i = 0; i < 5; i++) {
            check(queue.dequeue() == i);
        }
        for (int i = 8; i < 100; i++) {
            queue.enqueue(i);
        }
        for (int i = 5; i < 100; i++) {
            check(queue.element() == i && queue.size() == 100 - i);
            check(queue.dequeue() == i);
        }
        check(queue.isEmpty());
        queue.enqueue(3);
        queue.enqueue(4);
        queue.clear();
        check(queue.isEmpty());
        queue.enqueue(5);
        check(queue.dequeue() == 5);
    }

    public static void main(String[] args) {
        test(new ArrayQueue<>());
        test(new LinkedQueue<>());

        ArrayQueueModule.clear();
        checkEmpty(ArrayQueueModule::dequeue);
        ArrayQueueModule.enqueue("А");
        ArrayQueueModule.enqueue("Б");
        check(ArrayQueueModule.element().equals("А") && ArrayQueueModule.size() == 2);
        check(ArrayQueueModule.dequeue().equals("А"));
        check(ArrayQueueModule.element().equals("Б"));
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty());

        ArrayQueueADT<Integer> a = new ArrayQueueADT<>();
        ArrayQueueADT<Integer> b = new ArrayQueueADT<>();
        ArrayQueueADT.enqueue(a, 10);
        ArrayQueueADT.enqueue(a, 20);
        ArrayQueueADT.enqueue(b, 30);
        check(ArrayQueueADT.element(a) == 10 && ArrayQueueADT.size(a) == 2);
        check(ArrayQueueADT.dequeue(a) == 10 && ArrayQueueADT.element(a) == 20);
        ArrayQueueADT.clear(a);
        check(ArrayQueueADT.isEmpty(a) && ArrayQueueADT.dequeue(b) == 30);
        checkEmpty(() -> ArrayQueueADT.element(a));
        System.out.println("Тесты очередей пройдены");
    }
}
