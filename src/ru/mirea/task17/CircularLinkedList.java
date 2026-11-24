package ru.mirea.task17;

final class CircularLinkedList implements ProductList {
    private static final class Node {
        private final Product product;
        private Node next;

        private Node(Product product) {
            this.product = product;
        }
    }

    private Node tail;

    @Override
    public void add(Product product) {
        Node node = new Node(product);
        if (isEmpty()) {
            node.next = node;
        } else {
            node.next = tail.next;
            tail.next = node;
        }
        tail = node;
    }

    @Override
    public boolean remove(int id) {
        if (isEmpty()) {
            return false;
        }

        Node head = tail.next;
        Node previous = tail;
        Node node = head;
        do {
            if (node.product.getId() == id) {
                if (node == node.next) {
                    tail = null;
                } else {
                    previous.next = node.next;
                    if (node == tail) {
                        tail = previous;
                    }
                }
                return true;
            }
            previous = node;
            node = node.next;
        } while (node != head);
        return false;
    }

    @Override
    public Product find(int id) {
        if (isEmpty()) {
            return null;
        }

        Node head = tail.next;
        Node node = head;
        do {
            if (node.product.getId() == id) {
                return node.product;
            }
            node = node.next;
        } while (node != head);
        return null;
    }

    @Override
    public void printAll() {
        if (isEmpty()) {
            return;
        }

        Node head = tail.next;
        Node node = head;
        do {
            node.product.print();
            node = node.next;
        } while (node != head);
    }

    @Override
    public void clear() {
        tail = null;
    }

    @Override
    public boolean isEmpty() {
        return tail == null;
    }
}
