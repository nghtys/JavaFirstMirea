package ru.mirea.task19;

public final class InvalidInnException extends Exception {
    private static final long serialVersionUID = 1L;

    public InvalidInnException(String message) {
        super(message);
    }
}
