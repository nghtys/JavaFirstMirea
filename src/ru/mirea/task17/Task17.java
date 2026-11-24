package ru.mirea.task17;

import java.util.NoSuchElementException;
import java.util.Scanner;

public final class Task17 {
    private static final String[] LIST_NAMES = {
            "Односвязный список", "Двусвязный список", "Кольцевой список"
    };

    public static void main(String[] args) {
        ProductList[] lists = new ProductList[LIST_NAMES.length];
        for (int i = 0; i < lists.length; i++) {
            lists[i] = createList(i);
        }

        System.out.println("Картотека товаров интернет-магазина");
        try (Scanner input = new Scanner(System.in)) {
            int selected = selectList(input);
            while (selected >= 0) {
                ProductList list = lists[selected];
                printMenu(LIST_NAMES[selected]);
                int command = Product.readNumber(input, "Команда: ", 0);
                switch (command) {
                    case 0 -> { return; }
                    case 1 -> {
                        lists[selected] = createList(selected);
                        System.out.println("Создан новый список");
                    }
                    case 2 -> addProduct(input, list);
                    case 3 -> {
                        int id = Product.readNumber(input, "Артикул: ", 1);
                        System.out.println(list.remove(id) ? "Товар удалён" : "Товар не найден");
                    }
                    case 4 -> showProduct(input, list);
                    case 5 -> {
                        if (list.isEmpty()) {
                            System.out.println("Список пуст");
                        } else {
                            list.printAll();
                        }
                    }
                    case 6 -> {
                        list.clear();
                        System.out.println("Список очищен");
                    }
                    case 7 -> System.out.println(list.isEmpty() ? "Список пуст" : "Список содержит товары");
                    case 8 -> selected = selectList(input);
                    default -> System.out.println("Нет такой команды");
                }
            }
        } catch (NoSuchElementException ignored) {
            System.out.println("\nВвод завершён");
        }
    }

    private static ProductList createList(int selected) {
        return switch (selected) {
            case 0 -> new SinglyLinkedList();
            case 1 -> new DoublyLinkedList();
            case 2 -> new CircularLinkedList();
            default -> throw new IllegalArgumentException("Неизвестный вид списка");
        };
    }

    private static int selectList(Scanner input) {
        System.out.println("\nВыберите вид списка:");
        for (int i = 0; i < LIST_NAMES.length; i++) {
            System.out.println((i + 1) + ". " + LIST_NAMES[i]);
        }
        System.out.println("0. Выйти");

        while (true) {
            int choice = Product.readNumber(input, "Вид списка: ", 0);
            if (choice <= LIST_NAMES.length) {
                return choice - 1;
            }
            System.out.println("Нет такого вида списка.");
        }
    }

    private static void printMenu(String listName) {
        System.out.println("\n" + listName);
        System.out.println("1. Создать пустой список");
        System.out.println("2. Добавить товар");
        System.out.println("3. Удалить товар");
        System.out.println("4. Показать товар по артикулу");
        System.out.println("5. Показать все товары");
        System.out.println("6. Очистить список");
        System.out.println("7. Проверить, пуст ли список");
        System.out.println("8. Выбрать другой вид списка");
        System.out.println("0. Выйти");
    }

    private static void addProduct(Scanner input, ProductList list) {
        Product product = Product.readFrom(input);
        if (list.find(product.getId()) != null) {
            System.out.println("Товар с таким артикулом уже есть");
            return;
        }
        list.add(product);
        System.out.println("Товар добавлен");
    }

    private static void showProduct(Scanner input, ProductList list) {
        int id = Product.readNumber(input, "Артикул: ", 1);
        Product product = list.find(id);
        if (product == null) {
            System.out.println("Товар не найден");
        } else {
            product.print();
        }
    }
}
