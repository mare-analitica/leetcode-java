package br.com.mareanalitica.leetcode.grafo;

import java.util.ArrayDeque;
import java.util.Queue;

/** 994. Rotting Oranges: https://leetcode.com/problems/rotting-oranges/ */
public class RottingOranges {
    private static final int[][] VIZINHOS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        Queue<int[]> fila = new ArrayDeque<>();
        int frescas = 0;
        for (int l = 0; l < grid.length; l++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[l][c] == 2) fila.add(new int[] {l, c});
                else if (grid[l][c] == 1) frescas++;
            }
        }
        int minutos = 0;
        while (!fila.isEmpty() && frescas > 0) {
            int tamanho = fila.size();
            for (int i = 0; i < tamanho; i++) {
                int[] podre = fila.poll();
                for (int[] d : VIZINHOS) {
                    int l = podre[0] + d[0];
                    int c = podre[1] + d[1];
                    if (l >= 0 && c >= 0 && l < grid.length && c < grid[0].length && grid[l][c] == 1) {
                        grid[l][c] = 2;
                        frescas--;
                        fila.add(new int[] {l, c});
                    }
                }
            }
            minutos++;
        }
        return frescas == 0 ? minutos : -1;
    }
}
