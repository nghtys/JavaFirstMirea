package ru.mirea.task20;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.DoubleBinaryOperator;

public final class Matrix<T extends Number> {
    private final List<List<T>> values;

    public Matrix(T[][] values) {
        if (values.length == 0 || values[0] == null || values[0].length == 0) {
            throw new IllegalArgumentException("Матрица должна быть непустой");
        }
        int columns = values[0].length;
        this.values = new ArrayList<>(values.length);
        for (T[] row : values) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("Все строки должны быть одинаковой длины");
            }
            this.values.add(List.copyOf(Arrays.asList(row)));
        }
    }

    private Matrix(List<List<T>> values) {
        this.values = values;
    }

    public int rowCount() {
        return values.size();
    }

    public int columnCount() {
        return values.get(0).size();
    }

    public T get(int row, int column) {
        return values.get(row).get(column);
    }

    // Арифметические операции возвращают Matrix<Double> для матриц разных числовых типов.
    public Matrix<Double> add(Matrix<?> other) {
        return combine(other, Double::sum);
    }

    public Matrix<Double> subtract(Matrix<?> other) {
        return combine(other, (left, right) -> left - right);
    }

    public Matrix<Double> multiply(Matrix<?> other) {
        if (columnCount() != other.rowCount()) {
            throw new IllegalArgumentException("Число столбцов первой матрицы должно равняться числу строк второй");
        }
        return generate(rowCount(), other.columnCount(), (row, column) -> {
            double sum = 0.0;
            for (int i = 0; i < columnCount(); i++) {
                sum += get(row, i).doubleValue() * other.get(i, column).doubleValue();
            }
            return sum;
        });
    }

    public Matrix<Double> scale(Number factor) {
        double multiplier = factor.doubleValue();
        return generate(rowCount(), columnCount(), (row, column) -> get(row, column).doubleValue() * multiplier);
    }

    public Matrix<T> transpose() {
        return generate(columnCount(), rowCount(), (row, column) -> get(column, row));
    }

    private Matrix<Double> combine(Matrix<?> other, DoubleBinaryOperator operation) {
        if (rowCount() != other.rowCount() || columnCount() != other.columnCount()) {
            throw new IllegalArgumentException("Размеры матриц должны совпадать");
        }
        return generate(rowCount(), columnCount(), (row, column) ->
                operation.applyAsDouble(get(row, column).doubleValue(), other.get(row, column).doubleValue()));
    }

    private static <N extends Number> Matrix<N> generate(
            int rows, int columns, BiFunction<Integer, Integer, N> element) {
        List<List<N>> values = new ArrayList<>(rows);
        for (int row = 0; row < rows; row++) {
            List<N> line = new ArrayList<>(columns);
            for (int column = 0; column < columns; column++) {
                line.add(element.apply(row, column));
            }
            values.add(line);
        }
        return new Matrix<>(values);
    }

    @Override
    public String toString() {
        List<String> lines = new ArrayList<>(rowCount());
        for (List<T> row : values) {
            lines.add(row.toString());
        }
        return String.join(System.lineSeparator(), lines);
    }
}
