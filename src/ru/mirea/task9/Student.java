package ru.mirea.task9;

public final class Student implements Comparable<Student>, MyComparable<Student> {
    private final int idNumber;
    private final String name;
    private final double gpa;

    public Student(int idNumber, String name, double gpa) {
        this.idNumber = idNumber;
        this.name = name;
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(idNumber, other.idNumber);
    }

    @Override
    public String toString() {
        return idNumber + " " + name + " " + gpa;
    }
}
