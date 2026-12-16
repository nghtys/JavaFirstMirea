package ru.mirea.task31;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public final class Task31 {
    private static final Path FILE = Path.of("input31.TXT");
    private final TwoThreeTree tree = new TwoThreeTree();
    private final BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

    private void load() throws IOException {
        if (!Files.exists(FILE)) {
            return;
        }
        try (BufferedReader reader = Files.newBufferedReader(FILE)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    Processor record = Processor.parse(line);
                    if (!tree.add(record)) {
                        throw new IllegalArgumentException("Повторный ключ в файле " + record.key());
                    }
                }
            }
        }
    }

    private void save() throws IOException {
        Files.write(FILE, tree.records().stream().map(Processor::toLine).toList());
    }

    private String readField(String prompt) throws IOException {
        System.out.print(prompt + " ");
        String line = input.readLine();
        if (line == null) {
            throw new IOException("Ввод прерван");
        }
        return line.strip();
    }

    private void add(int key) throws IOException {
        if (tree.find(key) != null) {
            System.out.println("Запись с ключом " + key + " уже существует");
            return;
        }
        String name = readField("Название процессора");
        BigDecimal frequency = new BigDecimal(readField("Тактовая частота (ГГц)").replace(',', '.'));
        int cache = Integer.parseInt(readField("Размер кеш-памяти (Кб)"));
        BigDecimal bus = new BigDecimal(readField("Частота системной шины (ГГц)").replace(',', '.'));
        int specInt = Integer.parseInt(readField("SPECint"));
        int specFp = Integer.parseInt(readField("SPECfp"));
        tree.add(new Processor(key, name, frequency, cache, bus, specInt, specFp));
    }

    private static int parseVariant(String value) {
        if (!value.matches("[1-6][РСрсPpCc]?")) {
            throw new IllegalArgumentException("Выберите вариант от 1 до 6");
        }
        return value.charAt(0) - '0';
    }

    private static int parseKey(String[] parts) {
        if (parts.length != 2) {
            throw new IllegalArgumentException("Укажите ключ записи");
        }
        int key = Integer.parseInt(parts[1]);
        if (key <= 0 || key == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Недопустимый ключ");
        }
        return key;
    }

    private void run(int variant) throws IOException {
        load();
        String line;
        while ((line = input.readLine()) != null) {
            if (line.isBlank()) {
                continue;
            }
            String[] parts = line.strip().split("\\s+", 2);
            try {
                switch (parts[0].toUpperCase(Locale.ROOT)) {
                    case "L" -> System.out.println(tree.format(parts.length == 1 ? variant : parseVariant(parts[1])));
                    case "A" -> add(parseKey(parts));
                    case "D" -> {
                        int key = parseKey(parts);
                        if (!tree.delete(key)) {
                            System.out.println("Запись с ключом " + key + " не найдена/не существует");
                        }
                    }
                    case "S" -> save();
                    case "E" -> {
                        return;
                    }
                    default -> System.out.println("Неизвестная команда");
                }
            } catch (NumberFormatException e) {
                System.out.println("Неверный формат числа");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        try {
            new Task31().run(args.length == 0 ? 1 : parseVariant(args[0]));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}
