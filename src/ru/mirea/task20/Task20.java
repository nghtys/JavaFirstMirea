package ru.mirea.task20;

import java.io.Serializable;

public final class Task20 {
    public static void main(String[] args) {
        GenericTriple<String, Dog, Integer> triple = new GenericTriple<>("Карточка", new Dog("Шарик"), 7);
        System.out.printf("%s, %s, № %d%n", triple.getFirst(), triple.getSecond().getName(), triple.getThird());
        triple.printClassNames();

        MinMax<Integer> minMax = new MinMax<>(new Integer[]{7, -2, 12, 3});
        System.out.printf("%nМинимум = %d, максимум = %d%n", minMax.min(), minMax.max());

        System.out.println("\nСумма = " + Calculator.sum(8, 2.5));
        System.out.println("Произведение = " + Calculator.multiply(8, 2.5));
        System.out.println("Частное = " + Calculator.divide(8, 2.5));
        System.out.println("Разность = " + Calculator.subtraction(8, 2.5));

        Matrix<Integer> left = new Matrix<>(new Integer[][]{{1, 2}, {3, 4}});
        Matrix<Double> right = new Matrix<>(new Double[][]{{0.5, 1.0}, {2.0, 3.0}});
        System.out.println("\nСложение матриц\n" + left.add(right));
        System.out.println("\nВычитание матриц\n" + left.subtract(right));
        System.out.println("\nУмножение матриц\n" + left.multiply(right));
        System.out.println("\nУмножение на 2\n" + left.scale(2));
        System.out.println("\nТранспонирование\n" + left.transpose());
    }

    private static final class Dog extends Animal implements Serializable {
        private static final long serialVersionUID = 1L;
        private final String name;

        private Dog(String name) {
            this.name = name;
        }

        @Override
        public String getName() {
            return name;
        }
    }
}
