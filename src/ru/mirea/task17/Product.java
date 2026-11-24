package ru.mirea.task17;

import java.util.Scanner;

final class Product {
    private final int id;
    private final String name;
    private final int quantity;

    private Product(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    static Product readFrom(Scanner input) {
        int id = readNumber(input, "Артикул: ", 1);
        String name;
        do {
            System.out.print("Название товара: ");
            name = input.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Введите название.");
            }
        } while (name.isEmpty());

        int quantity = readNumber(input, "Количество: ", 0);
        return new Product(id, name, quantity);
    }

    static int readNumber(Scanner input, String prompt, int minimum) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                int number = Integer.parseInt(line);
                if (number >= minimum) {
                    return number;
                }
            } catch (NumberFormatException ignored) {

            }
            System.out.println("Введите целое число не меньше " + minimum );
        }
    }

    int getId() {
        return id;
    }

    void print() {
        System.out.println("Артикул " + id + " | " + name + " | " + quantity + " шт.");
    }
}
