package ru.mirea.task17;

final class DoublyLinkedList implements ProductList {
    private static final class Node {
        private final Product product;
        private Node previous;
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
        node.previous = tail;
        if (isEmpty()) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
    }

    @Override
    public boolean remove(int id) {
        Node node = findNode(id);
        if (node == null) {
            return false;
        }

        if (node.previous == null) {
            head = node.next;
        } else {
            node.previous.next = node.next;
        }

        if (node.next == null) {
            tail = node.previous;
        } else {
            node.next.previous = node.previous;
        }
        return true;
    }

    @Override
    public Product find(int id) {
        Node node = findNode(id);
        return node == null ? null : node.product;
    }

    private Node findNode(int id) {
        for (Node node = head; node != null; node = node.next) {
            if (node.product.getId() == id) {
                return node;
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
