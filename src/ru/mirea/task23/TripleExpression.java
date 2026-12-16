package ru.mirea.task23;

public interface TripleExpression extends Expression {
    int evaluate(int x, int y, int z);

    @Override
    default int evaluate(int x) {
        return evaluate(x, x, x);
    }
}
