package ru.mirea.task18;

import java.util.Scanner;

public final class ThrowsDemo {
    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    public void getDetailsWithLocalCatch(String key) {
        try {
            System.out.println(getDetails(key));
        } catch (NullPointerException e) {
            System.out.println("Обработано при получении данных: " + e.getMessage());
        }
    }

    public void printMessage(String key) {
        try {
            System.out.println(getDetails(key));
        } catch (NullPointerException e) {
            System.out.println("Обработано в printMessage: " + e.getMessage());
        }
    }

    public void getKey(Scanner input) {
        while (true) {
            System.out.print("Введите ключ: ");
            if (!input.hasNextLine()) {
                return;
            }
            try {
                printDetails(input.nextLine());
                return;
            } catch (Exception e) {
                System.out.println(e.getMessage() + ". Попробуйте снова.");
            }
        }
    }

    public void printDetails(String key) throws Exception {
        System.out.println(getRequiredDetails(key));
    }

    private String getRequiredDetails(String key) throws Exception {
        if (key == null || key.isBlank()) {
            throw new Exception("Ключ пуст");
        }
        return getDetails(key);
    }
}
