package ru.mirea.task30;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeMap;

public final class Huffman {
    private record Node(long weight, char symbol, Node left, Node right) {
        boolean isLeaf() {
            return left == null;
        }
    }

    private final Node root;
    private final Map<Character, String> codes = new TreeMap<>();

    public Huffman(String text) {
        Map<Character, Integer> frequencies = new TreeMap<>();
        for (char symbol : text.toCharArray()) {
            frequencies.merge(symbol, 1, Integer::sum);
        }
        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingLong(Node::weight));
        frequencies.forEach((symbol, count) -> queue.add(new Node(count, symbol, null, null)));
        root = build(queue);
        if (root != null) {
            collectCodes(root, "");
        }
    }

    private static Node build(PriorityQueue<Node> queue) {
        while (queue.size() > 1) {
            Node left = queue.remove();
            Node right = queue.remove();
            queue.add(new Node(left.weight + right.weight, '\0', left, right));
        }
        return queue.poll();
    }

    public static long minimumPathCost(int[] weights) {
        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingLong(Node::weight));
        for (int weight : weights) {
            if (weight < 0) {
                throw new IllegalArgumentException("Отрицательный вес");
            }
            queue.add(new Node(weight, '\0', null, null));
        }
        return pathCost(build(queue), 0);
    }

    private static long pathCost(Node node, int depth) {
        if (node == null) {
            return 0;
        }
        if (node.isLeaf()) {
            return node.weight * depth;
        }
        return pathCost(node.left, depth + 1) + pathCost(node.right, depth + 1);
    }

    private void collectCodes(Node node, String prefix) {
        if (node.isLeaf()) {
            codes.put(node.symbol, prefix.isEmpty() ? "0" : prefix);
        } else {
            collectCodes(node.left, prefix + "0");
            collectCodes(node.right, prefix + "1");
        }
    }

    public Map<Character, String> codes() {
        return Collections.unmodifiableMap(codes);
    }

    public String encode(String text) {
        StringBuilder bits = new StringBuilder();
        for (char symbol : text.toCharArray()) {
            String code = codes.get(symbol);
            if (code == null) {
                throw new IllegalArgumentException("Неизвестный символ " + symbol);
            }
            bits.append(code);
        }
        return bits.toString();
    }

    public String decode(String bits) {
        StringBuilder text = new StringBuilder();
        Node node = root;
        for (int i = 0; i < bits.length(); i++) {
            char bit = bits.charAt(i);
            if (root == null || (bit != '0' && bit != '1') || (root.isLeaf() && bit != '0')) {
                throw new IllegalArgumentException("Неверный код");
            }
            if (!root.isLeaf()) {
                node = bit == '0' ? node.left : node.right;
            }
            if (node.isLeaf()) {
                text.append(node.symbol);
                node = root;
            }
        }
        if (node != root) {
            throw new IllegalArgumentException("Незавершённый код");
        }
        return text.toString();
    }
}
