package ru.mirea.task29;

import java.util.Scanner;
import java.util.StringJoiner;

public final class ShortestPaths {
    private static final int INF = 1_000_000_000;

    public static int[][] floydWarshall(int[][] graph) {
        int n = graph.length;
        int[][] distance = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                distance[i][j] = graph[i][j] == 0 ? INF : graph[i][j];
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    distance[i][j] = Math.min(distance[i][j], distance[i][k] + distance[k][j]);
                }
            }
        }

        for (int[] row : distance) {
            for (int j = 0; j < n; j++) {
                if (row[j] == INF) {
                    row[j] = 0;
                }
            }
        }
        return distance;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[][] graph = new int[n][n];
        for (int[] row : graph) {
            for (int j = 0; j < n; j++) {
                row[j] = input.nextInt();
            }
        }
        for (int[] row : floydWarshall(graph)) {
            StringJoiner line = new StringJoiner(" ");
            for (int distance : row) {
                line.add(Integer.toString(distance));
            }
            System.out.println(line);
        }
    }
}
