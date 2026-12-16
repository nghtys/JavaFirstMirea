package ru.mirea.task19;

import java.util.Map;
import java.util.Scanner;

public final class Checkout {
    private static final int[] FIRST_CHECK_DIGIT = {7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
    private static final int[] SECOND_CHECK_DIGIT = {3, 7, 2, 4, 10, 3, 5, 9, 4, 6, 8};

    // В учебном реестре использованы вымышленные ФИО и тестовые номера.
    private static final String DEMO_NAME = "Иванов Иван Иванович";
    private static final String DEMO_INN = "000000000184";
    private static final Map<String, String> CLIENTS = Map.of(
            DEMO_INN, DEMO_NAME,
            "000000000258", "Петрова Анна Сергеевна"
    );

    public static void main(String[] args) {
        System.out.printf("Учебный клиент: %s, ИНН %s%n", DEMO_NAME, DEMO_INN);
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("ФИО покупателя: ");
            if (!input.hasNextLine()) {
                return;
            }
            String fullName = input.nextLine();
            System.out.print("ИНН покупателя: ");
            if (!input.hasNextLine()) {
                return;
            }
            verifyClient(fullName, input.nextLine());
            System.out.println("Заказ оформлен.");
        } catch (InvalidInnException e) {
            System.out.println("Заказ отклонён. " + e.getMessage());
        }
    }

    public static void verifyClient(String fullName, String inn) throws InvalidInnException {
        String number = inn.strip();
        if (!number.matches("[0-9]{12}")
                || number.charAt(10) - '0' != checkDigit(number, FIRST_CHECK_DIGIT)
                || number.charAt(11) - '0' != checkDigit(number, SECOND_CHECK_DIGIT)) {
            throw new InvalidInnException("Неверный формат или контрольные цифры ИНН.");
        }

        String registeredName = CLIENTS.get(number);
        if (registeredName == null || !registeredName.equalsIgnoreCase(fullName.strip().replaceAll("\\s+", " "))) {
            throw new InvalidInnException("ИНН не соответствует ФИО в учебном реестре.");
        }
    }

    private static int checkDigit(String inn, int[] weights) {
        int sum = 0;
        for (int i = 0; i < weights.length; i++) {
            sum += (inn.charAt(i) - '0') * weights[i];
        }
        return sum % 11 % 10;
    }
}
