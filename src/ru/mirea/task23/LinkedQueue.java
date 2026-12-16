package ru.mirea.task23;

public final class LinkedQueue<T> extends AbstractQueue<T> {
    private static final class Node<T> {
        private final T value;
        private Node<T> next;

        private Node(T value) {
            this.value = value;
        }
    }

    // У пустой очереди обе ссылки равны null, у непустой tail.next == null.
    private Node<T> head;
    private Node<T> tail;

    @Override
    protected void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (isEmpty()) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
    }

    @Override
    protected T first() {
        return head.value;
    }

    @Override
    protected void removeFirst() {
        head = head.next;
        if (head == null) {
            tail = null;
        }
    }
}
