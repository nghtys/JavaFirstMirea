package ru.mirea.task19;

import ru.mirea.task9.Sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public final class LabClass {
    private final StudentRecord[] students;

    public LabClass(StudentRecord[] students) {
        this.students = Arrays.copyOf(students, students.length, StudentRecord[].class);
    }

    public void sortByGpa() {
        Comparator<StudentRecord> order = Comparator.comparingDouble(StudentRecord::gpa)
                .reversed()
                .thenComparing(StudentRecord::fullName, String.CASE_INSENSITIVE_ORDER);
        Sorting.quickSort(Arrays.asList(students), order);
    }

    public List<StudentRecord> getStudents() {
        return List.of(students);
    }

    public List<StudentRecord> findByName(String fullName)
            throws EmptyStringException, StudentNotFoundException {
        String query = fullName.strip().replaceAll("\\s+", " ");
        if (query.isEmpty()) {
            throw new EmptyStringException();
        }

        List<StudentRecord> matches = new ArrayList<>();
        for (StudentRecord student : students) {
            if (student.fullName().equalsIgnoreCase(query)) {
                matches.add(student);
            }
        }
        if (matches.isEmpty()) {
            throw new StudentNotFoundException(query);
        }
        return matches;
    }
}
