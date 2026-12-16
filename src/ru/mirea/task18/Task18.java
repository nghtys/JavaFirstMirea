package ru.mirea.task18;

import java.util.Scanner;
import java.util.function.Consumer;

public final class Task18 {
    private static final String[] EXAMPLE_INPUTS = {"Qwerty", "0", "1.2", "1"};

    public static void main(String[] args) {
        Exception1 first = new Exception1();
        System.out.println("1. Деление на ноль");
        try {
            first.divideWithoutCatch(0);
        } catch (ArithmeticException e) {
            System.out.println("Целочисленное деление: " + e);
        }
        System.out.print("Деление double: ");
        first.divideWithFloatingPoint(0.0);
        first.exceptionDemo();
        System.out.println("После catch выполнение продолжается.");

        Exception2 second = new Exception2();
        runExamples("2. Отдельные обработчики исключений", second::exceptionDemo);
        runExamples("3. Один общий обработчик", second::demoWithGeneralCatch);
        System.out.println("catch (Exception) перед частными catch вызвал бы ошибку компиляции.");
        runExamples("4. Блок finally", second::demoWithFinally);
        System.out.println("finally выполняется и при исключении, и при успешном делении.");

        ThrowsDemo demo = new ThrowsDemo();
        System.out.println("\n5. Генерация NullPointerException и локальная обработка");
        try {
            demo.getDetails(null);
        } catch (NullPointerException e) {
            System.out.println(e);
        }
        demo.getDetailsWithLocalCatch(null);
        System.out.println("Обработчик в вызывающем методе может выбрать, как реагировать на неверный ключ.");

        System.out.println("\n6. Обработка ошибки в вызывающем методе printMessage");
        demo.printMessage("student");
        demo.printMessage(null);

        System.out.println("\n7. Передача проверяемого исключения по цепочке вызовов");
        System.out.println("getRequiredDetails и printDetails объявляют throws Exception.");
        try {
            demo.printDetails("");
        } catch (Exception e) {
            System.out.println("Исключение достигло main: " + e.getMessage());
        }

        System.out.println("\n8. Повторный ввод после ошибки");
        try (Scanner input = new Scanner(System.in)) {
            demo.getKey(input);
        }
    }

    private static void runExamples(String title, Consumer<String> demo) {
        System.out.println("\n" + title);
        for (String value : EXAMPLE_INPUTS) {
            System.out.print(value + " -> ");
            demo.accept(value);
        }
    }
}
