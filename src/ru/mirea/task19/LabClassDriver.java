package ru.mirea.task19;

import javax.swing.SwingUtilities;

public final class LabClassDriver {
    public static void main(String[] args) {
        StudentRecord[] students = {
                new Student("Смирнова Анна Павловна", 4.7),
                new Student("Иванов Иван Сергеевич", 4.9),
                new Student("Петрова Мария Андреевна", 4.5),
                new Student("Соколов Олег Игоревич", 4.7)
        };
        LabClass labClass = new LabClass(students);
        SwingUtilities.invokeLater(() -> new LabClassUI(labClass).show());
    }
}
