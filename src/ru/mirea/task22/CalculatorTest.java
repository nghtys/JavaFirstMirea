package ru.mirea.task22;

public final class CalculatorTest {
    private static final RpnCalculator calculator = new RpnCalculator();

    private static void check(String input, double expected) {
        double actual = calculator.calculate(input);
        if (Math.abs(actual - expected) > 1e-10) {
            throw new AssertionError(input + ": " + actual);
        }
    }

    private static void checkError(String input, String message) {
        try {
            calculator.calculate(input);
            throw new AssertionError(input);
        } catch (IllegalArgumentException | ArithmeticException e) {
            if (!e.getMessage().contains(message)) {
                throw new AssertionError(e);
            }
        }
    }

    public static void main(String[] args) {
        check("23+", 5);
        check("23*45*+", 26);
        check("23456*+-/", -2.0 / 31);
        check("12 3 / 2 -", 2);
        check(" -2,5  4 * ", -10);
        check("8 3 - 2 /", 2.5);
        checkError(null, "Введите");
        checkError(" ", "Введите");
        checkError("1 2 + *", "POP");
        checkError("+", "POP");
        checkError("1 2", "лишние");
        checkError("2 a +", "Некорректное");
        checkError("1 0 /", "ноль");
        checkError("1e308 2 *", "Переполнение");
        check("4 5 +", 9);
        System.out.println("Тесты калькулятора пройдены");
    }
}
