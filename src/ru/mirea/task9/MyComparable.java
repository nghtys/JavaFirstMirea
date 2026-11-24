package ru.mirea.task9;

@FunctionalInterface
public interface MyComparable<T> {
    int compareTo(T other);
}
