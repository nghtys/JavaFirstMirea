package ru.mirea.task32;

import java.util.Arrays;
import java.util.Scanner;
import java.util.StringJoiner;

public final class Task32 {
    private final int[] permutation;
    private final int[] direction;

    public Task32(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("N должно быть неотрицательным");
        }
        permutation = new int[n];
        direction = new int[n + 1];
        Arrays.fill(direction, -1);
        for (int i = 0; i < n; i++) {
            permutation[i] = i + 1;
        }
    }

    public int[] current() {
        return permutation.clone();
    }

    public boolean next() {
        int largest = 0;
        int position = -1;
        for (int i = 0; i < permutation.length; i++) {
            int value = permutation[i];
            int neighbor = i + direction[value];
            if (value > largest && neighbor >= 0 && neighbor < permutation.length
                    && value > permutation[neighbor]) {
                largest = value;
                position = i;
            }
        }
        if (position == -1) {
            return false;
        }
        int target = position + direction[largest];
        permutation[position] = permutation[target];
        permutation[target] = largest;
        for (int value = largest + 1; value < direction.length; value++) {
            direction[value] = -direction[value];
        }
        return true;
    }

    public static void main(String[] args) {
        int n = args.length == 0 ? new Scanner(System.in).nextInt() : Integer.parseInt(args[0]);
        Task32 generator = new Task32(n);
        do {
            StringJoiner line = new StringJoiner(" ");
            for (int value : generator.current()) {
                line.add(Integer.toString(value));
            }
            System.out.println(line);
        } while (generator.next());
    }
}
