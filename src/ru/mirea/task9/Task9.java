package ru.mirea.task9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Task9 {
    public static void main(String[] args) {
        Student[] students = {
                new Student(104, "Анна", 4.7),
                new Student(101, "Иван", 4.9),
                new Student(103, "Мария", 4.5),
                new Student(102, "Олег", 4.7)
        };

        Student[] byId = students.clone();
        Sorting.insertionSort(byId);
        printStudents("Сортировка вставками по номеру", Arrays.asList(byId));

        List<Student> byGpa = new ArrayList<>(Arrays.asList(students));
        Sorting.quickSort(byGpa, new SortingStudentsByGPA());
        printStudents("Быстрая сортировка по убыванию балла", byGpa);

        List<Student> firstGroup = Arrays.asList(students[0], students[1]);
        List<Student> secondGroup = Arrays.asList(students[2], students[3]);
        List<Student> merged = Sorting.mergeAndSort(firstGroup, secondGroup);
        printStudents("Объединение групп и сортировка слиянием по номеру", merged);

        MyComparable<Student> first = students[0];
        int comparison = first.compareTo(students[1]);
        System.out.println("\n Сравнение через MyComparable");
        System.out.println("Номер Анны больше номера Ивана: " + (comparison > 0));
    }

    private static void printStudents(String title, List<Student> students) {
        System.out.println("\n" + title);
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
