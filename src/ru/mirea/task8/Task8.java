package ru.mirea.task8;

import java.util.Scanner;

public class Task8 {
    // Задание 2. Числа от 1 до n.
    public static void oneToN(int n) {
        if (n > 1) {
            oneToN(n - 1);
            System.out.print(" ");
        }
        System.out.print(n);
    }

    // Задание 3. Числа от a до b.
    public static void fromAToB(int a, int b) {
        System.out.print(a);
        if (a != b) {
            System.out.print(" ");
            fromAToB(a < b ? a + 1 : a - 1, b);
        }
    }

    // Задание 5. Сумма цифр без строк и циклов.
    public static int sumDigits(long n) {
        if (n < 10) {
            return (int) n;
        }
        return (int) (n % 10) + sumDigits(n / 10);
    }

    // Задание 8. Проверка слова на палиндром.
    public static boolean palindrome(String word, int left, int right) {
        if (left >= right) {
            return true;
        }
        return word.charAt(left) == word.charAt(right)
                && palindrome(word, left + 1, right - 1);
    }

    // Задание 10. Разворот числа без строк, массивов и циклов.
    public static long reverseNumber(long n, long result) {
        if (n == 0) {
            return result;
        }
        if (n % 10 == 0) {
            throw new IllegalArgumentException("Число не должно содержать нули");
        }
        return reverseNumber(n / 10, Math.addExact(Math.multiplyExact(result, 10), n % 10));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in, "UTF-8");
        System.out.print("Номер задания (2, 3, 5, 8, 10): ");
        int task = input.nextInt();

        switch (task) {
            case 2:
                System.out.print("n: ");
                int n = input.nextInt();
                if (n < 1) {
                    System.out.println("Введите натуральное число");
                    return;
                }
                oneToN(n);
                System.out.println();
                break;
            case 3:
                System.out.print("A и B: ");
                fromAToB(input.nextInt(), input.nextInt());
                System.out.println();
                break;
            case 5:
                System.out.print("N: ");
                long number = input.nextLong();
                if (number < 1) {
                    System.out.println("Введите натуральное число");
                    return;
                }
                System.out.println(sumDigits(number));
                break;
            case 8:
                System.out.print("Слово: ");
                String word = input.next();
                System.out.println(palindrome(word, 0, word.length() - 1) ? "YES" : "NO");
                break;
            case 10:
                System.out.print("Число без нулей: ");
                long value = input.nextLong();
                if (value < 1) {
                    System.out.println("Введите натуральное число");
                    return;
                }
                System.out.println(reverseNumber(value, 0));
                break;
            default:
                System.out.println("Нет такого задания");
        }
    }
}
