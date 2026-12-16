package ru.mirea.task21;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public final class Task21 {
    public static void main(String[] args) {
        System.out.println("Массив строк → список: " + ArrayStorage.toList(new String[]{"альфа", "бета"}));
        System.out.println("Массив чисел → список: " + ArrayStorage.toList(new Double[]{1.5, 2.0}));

        ArrayStorage<Integer> integers = ArrayStorage.fromArray(new int[]{10, 20, 30}, Integer.class);
        ArrayStorage<Long> longs = ArrayStorage.fromArray(new long[]{100L, 200L}, Long.class);
        System.out.println("Список из int[]: " + integers.toList());
        System.out.println("Элемент int[] с индексом 1: " + integers.get(1));
        System.out.println("Элемент long[] с индексом 0: " + longs.get(0));

        System.out.println("\nПервые пять элементов каталога");
        try {
            Path directory = Path.of(args.length == 0 ? "." : args[0]);
            List<Path> entries = DirectoryListing.listAndPrintFirstFive(directory);
            System.out.println("Всего элементов: " + entries.size());
        } catch (IOException | InvalidPathException e) {
            System.out.println("Не удалось прочитать каталог: " + e.getMessage());
        }

        System.out.println("\nКоллекции");
        Solution<String, Integer, Boolean> example = new Solution<>("a", 1, true);
        System.out.println(Solution.newArrayList(example.getFirst(), "b", "a"));
        System.out.println(Solution.newHashSet(example.getThird(), false, true));
        System.out.println(Solution.newHashMap(Map.entry(example.getFirst(), example.getSecond()), Map.entry("b", 2)));
    }
}
