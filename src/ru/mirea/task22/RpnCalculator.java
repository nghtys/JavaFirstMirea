package ru.mirea.task22;

import java.util.ArrayDeque;
import java.util.Deque;

public final class RpnCalculator {
    public double calculate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Введите выражение");
        }

        String input = expression.strip();
        String[] tokens = input.matches("[0-9+*/-]+[+*/-]") ? input.split("") : input.split("\\s+");
        Deque<Double> stack = new ArrayDeque<>();
        for (String token : tokens) {
            double value;
            if (token.length() == 1 && "+-*/".contains(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Невозможно выполнить POP для пустого стека");
                }
                double right = stack.pop();
                double left = stack.pop();
                value = apply(left, right, token);
            } else {
                if (!token.matches("[+-]?(\\d+([.,]\\d*)?|[.,]\\d+)([eE][+-]?\\d+)?")) {
                    throw new IllegalArgumentException("Некорректное значение: " + token);
                }
                value = Double.parseDouble(token.replace(',', '.'));
            }
            if (!Double.isFinite(value)) {
                throw new ArithmeticException("Переполнение");
            }
            stack.push(value);
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("В стеке остались лишние числа");
        }
        return stack.pop();
    }

    private double apply(double left, double right, String operation) {
        return switch (operation) {
            case "+" -> left + right;
            case "-" -> left - right;
            case "*" -> left * right;
            case "/" -> {
                if (right == 0) {
                    throw new ArithmeticException("Деление на ноль");
                }
                yield left / right;
            }
            default -> throw new IllegalArgumentException("Неизвестная операция");
        };
    }
}
