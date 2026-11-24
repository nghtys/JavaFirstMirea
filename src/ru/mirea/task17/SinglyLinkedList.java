package ru.mirea.task17;

final class SinglyLinkedList implements ProductList {
    private static final class Node {
        private final Product product;
        private Node next;

        private Node(Product product) {
            this.product = product;
        }
    }

    private Node head;
    private Node tail;

    @Override
    public void add(Product product) {
        Node node = new Node(product);
        if (isEmpty()) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
    }

    @Override
    public boolean remove(int id) {
        Node previous = null;
        for (Node node = head; node != null; node = node.next) {
            if (node.product.getId() == id) {
                if (previous == null) {
                    head = node.next;
                } else {
                    previous.next = node.next;
                }
                if (node == tail) {
                    tail = previous;
                }
                return true;
            }
            previous = node;
        }
        return false;
    }

    @Override
    public Product find(int id) {
        for (Node node = head; node != null; node = node.next) {
            if (node.product.getId() == id) {
                return node.product;
            }
        }
        return null;
    }

    @Override
    public void printAll() {
        for (Node node = head; node != null; node = node.next) {
            node.product.print();
        }
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }
}
