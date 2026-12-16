package ru.mirea.task19;

public final class EmptyStringException extends Exception {
    private static final long serialVersionUID = 1L;

    public EmptyStringException() {
        super("Введите ФИО студента.");
    }
}
