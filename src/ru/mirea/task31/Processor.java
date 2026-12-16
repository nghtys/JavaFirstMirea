package ru.mirea.task31;

import java.math.BigDecimal;

public record Processor(int key, String name, BigDecimal frequency, int cache,
                        BigDecimal busFrequency, int specInt, int specFp) {
    public Processor {
        name = name.strip();
        if (name.isEmpty() || name.length() > 30 || name.contains(",")) {
            throw new IllegalArgumentException("Название должно быть от 1 до 30 символов без запятых");
        }
        if (key <= 0 || cache < 0 || specInt <= 0 || specFp <= 0
                || key == Integer.MAX_VALUE || cache == Integer.MAX_VALUE
                || specInt == Integer.MAX_VALUE || specFp == Integer.MAX_VALUE
                || frequency.signum() <= 0 || busFrequency.signum() <= 0) {
            throw new IllegalArgumentException("Недопустимые параметры процессора");
        }
    }

    public static Processor parse(String line) {
        String[] fields = line.strip().split("\\s*,\\s*", -1);
        if (fields.length != 7) {
            throw new IllegalArgumentException("В записи должно быть семь полей");
        }
        return new Processor(Integer.parseInt(fields[0]), fields[1], new BigDecimal(fields[2]),
                Integer.parseInt(fields[3]), new BigDecimal(fields[4]),
                Integer.parseInt(fields[5]), Integer.parseInt(fields[6]));
    }

    public String toLine() {
        return key + ", " + name + ", " + frequency + ", " + cache + ", "
                + busFrequency + ", " + specInt + ", " + specFp;
    }
}
