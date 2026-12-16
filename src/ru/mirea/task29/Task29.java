package ru.mirea.task29;

import java.util.Scanner;

public final class Task29 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int roads = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int edge = input.nextInt();
                if (i < j && edge == 1) {
                    roads++;
                }
            }
        }
        System.out.println(roads);
    }
}
