package ru.mirea.task23;

public final class Multiply extends BinaryOperation {
    public Multiply(TripleExpression left, TripleExpression right) {
        super(left, right);
    }

    @Override
    protected int apply(int a, int b) {
        return Math.multiplyExact(a, b);
    }
}
