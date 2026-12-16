package ru.mirea.task27;

import java.util.NavigableSet;
import java.util.TreeSet;

public final class Task27 {
    public static void main(String[] args) {
        hashtab<Integer> dictionary = new hashtab<>();
        String[] keys = {"семь", "два", "девять", "пять", "один", "десять", "три", "восемь", "шесть", "четыре"};
        int[] values = {7, 2, 9, 5, 1, 10, 3, 8, 6, 4};
        NavigableSet<Integer> queue = new TreeSet<>();
        for (int i = 0; i < keys.length; i++) {
            dictionary.hashtabAdd(keys[i], values[i]);
            queue.add(dictionary.hashtabLookup(keys[i]));
        }

        String key = "семь";
        System.out.println(key + " = " + dictionary.hashtabLookup(key));
        dictionary.hashtabDelete(key);
        if (dictionary.hashtabLookup(key) == null) {
            System.out.println("Ключ " + key + " удалён");
        }

        for (int i = 0; i < 3; i++) {
            System.out.println(queue.pollFirst());
        }
    }
}
