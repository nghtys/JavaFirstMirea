package ru.mirea.task23;

public final class Variable implements TripleExpression {
    private final String name;

    public Variable(String name) {
        this.name = name;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return switch (name) {
            case "x" -> x;
            case "y" -> y;
            case "z" -> z;
            default -> throw new IllegalArgumentException("Неизвестная переменная: " + name);
        };
    }

    @Override
    public int evaluate(int x) {
        return x;
    }
}
