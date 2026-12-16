package ru.mirea.task19;

public final class StudentNotFoundException extends Exception {
    private static final long serialVersionUID = 1L;

    public StudentNotFoundException(String fullName) {
        super("Студент не найден: " + fullName);
    }
}
