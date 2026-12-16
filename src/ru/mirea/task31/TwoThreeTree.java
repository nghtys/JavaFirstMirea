package ru.mirea.task31;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.StringJoiner;

public final class TwoThreeTree {
    private static final class Node {
        final Processor record;
        final List<Node> children;
        int minimum;

        Node(Processor record) {
            this.record = record;
            children = List.of();
            minimum = record.key();
        }

        Node(Node first, Node second) {
            record = null;
            children = new ArrayList<>(4);
            children.add(first);
            children.add(second);
            minimum = first.minimum;
        }

        boolean isLeaf() {
            return record != null;
        }

        int childIndex(int key) {
            int i = 0;
            while (i + 1 < children.size() && key >= children.get(i + 1).minimum) {
                i++;
            }
            return i;
        }

        void updateMinimum() {
            minimum = children.get(0).minimum;
        }

        String label() {
            if (isLeaf()) {
                return Integer.toString(minimum);
            }
            return children.get(1).minimum + " " + (children.size() == 3 ? children.get(2).minimum : "–");
        }
    }

    private Node root;

    public Processor find(int key) {
        Node node = root;
        while (node != null && !node.isLeaf()) {
            node = node.children.get(node.childIndex(key));
        }
        return node != null && node.minimum == key ? node.record : null;
    }

    public boolean add(Processor record) {
        if (find(record.key()) != null) {
            return false;
        }
        Node leaf = new Node(record);
        if (root == null) {
            root = leaf;
        } else if (root.isLeaf()) {
            root = leaf.minimum < root.minimum ? new Node(leaf, root) : new Node(root, leaf);
        } else {
            Node right = insert(root, leaf);
            if (right != null) {
                root = new Node(root, right);
            }
        }
        return true;
    }

    private Node insert(Node node, Node leaf) {
        List<Node> children = node.children;
        int index = node.childIndex(leaf.minimum);
        Node child = children.get(index);
        if (child.isLeaf()) {
            children.add(leaf.minimum < child.minimum ? index : index + 1, leaf);
        } else {
            Node right = insert(child, leaf);
            if (right != null) {
                children.add(index + 1, right);
            }
        }
        node.updateMinimum();
        if (children.size() <= 3) {
            return null;
        }
        Node right = new Node(children.get(2), children.get(3));
        children.subList(2, 4).clear();
        return right;
    }

    public boolean delete(int key) {
        if (root == null) {
            return false;
        }
        if (root.isLeaf()) {
            if (root.minimum != key) {
                return false;
            }
            root = null;
            return true;
        }
        if (!delete(root, key)) {
            return false;
        }
        if (root.children.size() == 1) {
            root = root.children.get(0);
        }
        return true;
    }

    private boolean delete(Node node, int key) {
        int index = node.childIndex(key);
        Node child = node.children.get(index);
        if (child.isLeaf()) {
            if (child.minimum != key) {
                return false;
            }
            node.children.remove(index);
        } else {
            if (!delete(child, key)) {
                return false;
            }
            if (child.children.size() == 1) {
                rebalance(node.children, index);
            }
        }
        node.updateMinimum();
        return true;
    }

    private void rebalance(List<Node> siblings, int index) {
        Node node = siblings.get(index);
        Node left = index > 0 ? siblings.get(index - 1) : null;
        Node right = index + 1 < siblings.size() ? siblings.get(index + 1) : null;
        if (left != null && left.children.size() == 3) {
            node.children.add(0, left.children.remove(2));
            node.updateMinimum();
        } else if (right != null && right.children.size() == 3) {
            node.children.add(right.children.remove(0));
            right.updateMinimum();
        } else if (left != null) {
            left.children.addAll(node.children);
            siblings.remove(index);
        } else {
            node.children.addAll(siblings.remove(index + 1).children);
        }
    }

    private record Visit(Node node, int level) {
    }

    private Deque<Visit> traverse(boolean postOrder) {
        Deque<Visit> result = new ArrayDeque<>();
        Deque<Visit> stack = new ArrayDeque<>();
        if (root != null) {
            stack.push(new Visit(root, 1));
        }
        while (!stack.isEmpty()) {
            Visit visit = stack.pop();
            List<Node> children = visit.node.children;
            if (postOrder) {
                result.addFirst(visit);
                for (Node child : children) {
                    stack.push(new Visit(child, visit.level + 1));
                }
            } else {
                result.addLast(visit);
                for (int i = children.size() - 1; i >= 0; i--) {
                    stack.push(new Visit(children.get(i), visit.level + 1));
                }
            }
        }
        return result;
    }

    public List<Processor> records() {
        List<Processor> records = new ArrayList<>();
        for (Visit visit : traverse(false)) {
            if (visit.node.isLeaf()) {
                records.add(visit.node.record);
            }
        }
        return records;
    }

    public String format(int variant) {
        if (variant < 1 || variant > 6) {
            throw new IllegalArgumentException("Выберите вариант от 1 до 6");
        }
        if (root == null) {
            return "Дерево пусто";
        }
        if (variant <= 2) {
            List<StringJoiner> levels = new ArrayList<>();
            for (Visit visit : traverse(false)) {
                if (levels.size() < visit.level) {
                    levels.add(new StringJoiner(", "));
                }
                levels.get(visit.level - 1).add(visit.node.label());
            }
            if (variant == 1) {
                Collections.reverse(levels);
            }
            return String.join(System.lineSeparator(), levels.stream().map(StringJoiner::toString).toList());
        }
        StringJoiner line = new StringJoiner(", ");
        for (Visit visit : traverse(variant == 3 || variant == 5)) {
            String label = visit.node.label();
            if (variant >= 5) {
                label += " (уровень " + visit.level + ")";
            }
            line.add(label);
        }
        return line.toString();
    }
}
