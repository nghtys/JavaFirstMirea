package ru.mirea.task23;

public final class Add extends BinaryOperation {
    public Add(TripleExpression left, TripleExpression right) {
        super(left, right);
    }

    @Override
    protected int apply(int a, int b) {
        return Math.addExact(a, b);
    }
}
