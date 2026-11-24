package ru.mirea.task9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class Sorting {
    private Sorting() {
    }

    public static <T extends Comparable<? super T>> void insertionSort(T[] array) {
        for (int i = 1; i < array.length; i++) {
            T value = array[i];
            int j = i;

            while (j > 0 && array[j - 1].compareTo(value) > 0) {
                array[j] = array[j - 1];
                j--;
            }
            array[j] = value;
        }
    }

    public static <T> void quickSort(List<T> list, Comparator<? super T> order) {
        quickSort(list, order, 0, list.size() - 1);
    }

    private static <T> void quickSort(List<T> list, Comparator<? super T> order,
                                      int left, int right) {
        if (left >= right) {
            return;
        }

        int i = left;
        int j = right;
        T pivot = list.get(left + (right - left) / 2);

        while (i <= j) {
            while (order.compare(list.get(i), pivot) < 0) {
                i++;
            }
            while (order.compare(list.get(j), pivot) > 0) {
                j--;
            }
            if (i <= j) {
                Collections.swap(list, i, j);
                i++;
                j--;
            }
        }

        quickSort(list, order, left, j);
        quickSort(list, order, i, right);
    }

    public static <T extends Comparable<? super T>> List<T> mergeAndSort(
            List<? extends T> first, List<? extends T> second) {
        List<T> result = new ArrayList<>(first.size() + second.size());
        result.addAll(first);
        result.addAll(second);
        mergeSort(result, new ArrayList<>(result), 0, result.size());
        return result;
    }

    private static <T extends Comparable<? super T>> void mergeSort(
            List<T> list, List<T> buffer, int start, int end) {
        if (end - start < 2) {
            return;
        }

        int middle = start + (end - start) / 2;
        mergeSort(list, buffer, start, middle);
        mergeSort(list, buffer, middle, end);

        for (int i = start; i < end; i++) {
            buffer.set(i, list.get(i));
        }

        int left = start;
        int right = middle;
        for (int i = start; i < end; i++) {
            if (right == end || (left < middle
                    && buffer.get(left).compareTo(buffer.get(right)) <= 0)) {
                list.set(i, buffer.get(left++));
            } else {
                list.set(i, buffer.get(right++));
            }
        }
    }
}
