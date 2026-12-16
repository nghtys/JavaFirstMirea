package ru.mirea.task23;

public final class Subtract extends BinaryOperation {
    public Subtract(TripleExpression left, TripleExpression right) {
        super(left, right);
    }

    @Override
    protected int apply(int a, int b) {
        return Math.subtractExact(a, b);
    }
}
