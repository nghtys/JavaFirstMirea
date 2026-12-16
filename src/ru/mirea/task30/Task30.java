package ru.mirea.task30;

import ru.mirea.task30.BinaryTree.Node;

import java.util.Arrays;

public final class Task30 {
    private static Node sampleTree() {
        return new Node(4, new Node(2, new Node(1), new Node(3)), new Node(6, new Node(5), null));
    }

    private static void binaryTree() {
        Node root = sampleTree();
        System.out.println("Дерево " + BinaryTree.inOrder(root));
        System.out.println("Высота " + BinaryTree.height(root));
        System.out.println("Ширина " + BinaryTree.getMaxWidth(root));
        System.out.println("Число узлов " + BinaryTree.size(root));
        System.out.println("Найден узел 5 — " + BinaryTree.lookup(root, 5));
        System.out.println("Деревья совпадают — " + BinaryTree.sameTree(root, sampleTree()));
        BinaryTree.reverse(root);
        System.out.println("После отражения " + BinaryTree.inOrder(root));
        System.out.println("Деревья совпадают — " + BinaryTree.sameTree(root, sampleTree()));
    }

    private static void huffman(String text) {
        int[] weights = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41};
        int[] units = new int[weights.length];
        Arrays.fill(units, 1);
        System.out.println("Минимальная сумма длин путей " + Huffman.minimumPathCost(units));
        System.out.println("Минимальная взвешенная сумма " + Huffman.minimumPathCost(weights));

        Huffman code = new Huffman(text);
        String bits = code.encode(text);
        System.out.println(code.codes());
        System.out.println(bits);
        System.out.println(code.decode(bits));
    }

    private static void searchTree() {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value : new int[]{8, 3, 10, 1, 6, 14, 4, 7, 13, 12}) {
            tree.insert(value);
        }
        System.out.println("Поисковое дерево " + tree.traverse());
        System.out.println("Свойство BST выполняется — " + tree.isBST());
        System.out.println("Минимум " + tree.minimum() + ", максимум " + tree.maximum());
        tree.delete(3);
        System.out.println("После удаления 3 " + tree.traverse());
        tree.clear();
        System.out.println("После очистки " + tree.traverse());
    }

    private static int heightForOrder(int... first) {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value : first) {
            tree.insert(value);
        }
        for (int start = 1; start <= 2; start++) {
            for (int value = start; value <= 64; value += 2) {
                tree.insert(value);
            }
        }
        return tree.height();
    }

    public static void main(String[] args) {
        binaryTree();
        huffman(args.length == 0 ? "абракадабра" : String.join(" ", args));
        searchTree();
        System.out.println("Высота при вставке сначала нечётных чисел, затем чётных — " + heightForOrder());
        System.out.println("Высота при вставке сначала 32, 16, 48 — " + heightForOrder(32, 16, 48));
    }
}
