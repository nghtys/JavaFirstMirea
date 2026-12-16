package ru.mirea.task20;

public final class Calculator {
    private Calculator() {
    }

    public static <A extends Number, B extends Number> double sum(A first, B second) {
        return first.doubleValue() + second.doubleValue();
    }

    public static <A extends Number, B extends Number> double multiply(A first, B second) {
        return first.doubleValue() * second.doubleValue();
    }

    public static <A extends Number, B extends Number> double divide(A first, B second) {
        double divisor = second.doubleValue();
        if (divisor == 0.0) {
            throw new ArithmeticException("Деление на ноль");
        }
        return first.doubleValue() / divisor;
    }

    public static <A extends Number, B extends Number> double subtraction(A first, B second) {
        return first.doubleValue() - second.doubleValue();
    }
}
