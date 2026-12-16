package ru.mirea.task30;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public final class BinaryTree {
    public static final class Node {
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this(value, null, null);
        }

        public Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    private BinaryTree() {
    }

    public static int height(Node node) {
        return node == null ? 0 : 1 + Math.max(height(node.left), height(node.right));
    }

    public static int size(Node node) {
        return node == null ? 0 : 1 + size(node.left) + size(node.right);
    }

    public static int getMaxWidth(Node root) {
        if (root == null) {
            return 0;
        }
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        int max = 0;
        while (!queue.isEmpty()) {
            int width = queue.size();
            max = Math.max(max, width);
            for (int i = 0; i < width; i++) {
                Node current = queue.remove();
                if (current.left != null) {
                    queue.add(current.left);
                }
                if (current.right != null) {
                    queue.add(current.right);
                }
            }
        }
        return max;
    }

    public static boolean lookup(Node node, int value) {
        return node != null && (node.value == value || lookup(node.left, value) || lookup(node.right, value));
    }

    public static void reverse(Node node) {
        if (node != null) {
            Node temp = node.left;
            node.left = node.right;
            node.right = temp;
            reverse(node.left);
            reverse(node.right);
        }
    }

    public static boolean sameTree(Node a, Node b) {
        if (a == null || b == null) {
            return a == b;
        }
        return a.value == b.value && sameTree(a.left, b.left) && sameTree(a.right, b.right);
    }

    public static boolean isBST(Node root) {
        return isBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean isBST(Node node, long min, long max) {
        if (node == null) {
            return true;
        }
        return node.value > min && node.value < max
                && isBST(node.left, min, node.value) && isBST(node.right, node.value, max);
    }

    public static List<Integer> inOrder(Node root) {
        List<Integer> values = new ArrayList<>();
        walk(root, values);
        return values;
    }

    private static void walk(Node node, List<Integer> values) {
        if (node != null) {
            walk(node.left, values);
            values.add(node.value);
            walk(node.right, values);
        }
    }
}
