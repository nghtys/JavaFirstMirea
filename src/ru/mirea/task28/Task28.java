package ru.mirea.task28;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeSet;

public final class Task28 {
    public static <T extends Comparable<? super T>> TreeSet<T> toTreeSet(HashSet<T> values) {
        return new TreeSet<>(values);
    }

    public static HashMap<String, String> createMap() {
        HashMap<String, String> people = new HashMap<>();
        people.put("Иванов", "Иван");
        people.put("Смирнова", "Анна");
        people.put("Кузнецов", "Алексей");
        people.put("Попова", "Мария");
        people.put("Соколов", "Иван");
        people.put("Морозова", "Анна");
        people.put("Волков", "Павел");
        people.put("Петрова", "Елена");
        people.put("Орлов", "Иван");
        people.put("Соловьёв", "Никита");
        return people;
    }

    private static int countRepeated(Collection<String> names) {
        Map<String, Integer> counts = new HashMap<>();
        for (String name : names) {
            counts.merge(name, 1, Integer::sum);
        }
        int total = 0;
        for (int count : counts.values()) {
            if (count > 1) {
                total += count;
            }
        }
        return total;
    }

    public static int getSameFirstNameCount() {
        return countRepeated(createMap().values());
    }

    public static int getSameLastNameCount() {
        return countRepeated(createMap().keySet());
    }

    public static int getSameFirstNameCount(Map<String, String> people, String name) {
        return Collections.frequency(people.values(), name);
    }

    public static int getSameLastNameCount(Map<String, String> people, String surname) {
        return people.containsKey(surname) ? 1 : 0;
    }

    public static void main(String[] args) {
        HashSet<Integer> numbers = new HashSet<>();
        Collections.addAll(numbers, 9, 2, 5, 1, 2);
        TreeSet<Integer> sorted = toTreeSet(numbers);
        DoubleHashTable<String> table = new DoubleHashTable<>();
        table.put(1.5, "Анна");
        table.put(-2.75, "Иван");
        if (sorted.first() != 1 || sorted.last() != 9
                || getSameFirstNameCount() != 5 || getSameLastNameCount() != 0
                || !"Анна".equals(table.get(1.5)) || !table.remove(-2.75)) {
            throw new IllegalStateException("Ошибка при проверке коллекций");
        }
    }
}
