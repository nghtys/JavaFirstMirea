package ru.mirea.task23;

public final class ExpressionParser {
    private String input;
    private int position;

    public TripleExpression parse(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Пустое выражение");
        }
        input = expression;
        position = 0;
        TripleExpression result = sum();
        skipSpaces();
        if (position != input.length()) {
            throw error("Лишний символ '" + input.charAt(position) + "'");
        }
        return result;
    }

    private TripleExpression sum() {
        TripleExpression result = product();
        while (true) {
            if (take('+')) {
                result = new Add(result, product());
            } else if (take('-')) {
                result = new Subtract(result, product());
            } else {
                return result;
            }
        }
    }

    private TripleExpression product() {
        TripleExpression result = unary();
        while (true) {
            if (take('*')) {
                result = new Multiply(result, unary());
            } else if (take('/')) {
                result = new Divide(result, unary());
            } else {
                return result;
            }
        }
    }

    private TripleExpression unary() {
        if (take('-')) {
            skipSpaces();
            if (isDigit()) {
                return number(true);
            }
            return new Subtract(new Const(0), unary());
        }
        if (take('(')) {
            TripleExpression result = sum();
            if (!take(')')) {
                throw error("Ожидалась закрывающая скобка");
            }
            return result;
        }
        if (isDigit()) {
            return number(false);
        }
        if (position < input.length() && "xyz".indexOf(input.charAt(position)) >= 0) {
            return new Variable(String.valueOf(input.charAt(position++)));
        }
        throw error("Ожидалось число, переменная или скобка");
    }

    private Const number(boolean negative) {
        int start = position;
        while (isDigit()) {
            position++;
        }
        String digits = input.substring(start, position);
        try {
            return new Const(Integer.parseInt(negative ? "-" + digits : digits));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Число за пределами int в позиции " + (start + 1));
        }
    }

    private boolean isDigit() {
        return position < input.length() && input.charAt(position) >= '0' && input.charAt(position) <= '9';
    }

    private boolean take(char symbol) {
        skipSpaces();
        if (position < input.length() && input.charAt(position) == symbol) {
            position++;
            return true;
        }
        return false;
    }

    private void skipSpaces() {
        while (position < input.length() && Character.isWhitespace(input.charAt(position))) {
            position++;
        }
    }

    private IllegalArgumentException error(String message) {
        return new IllegalArgumentException(message + " в позиции " + (position + 1));
    }
}
