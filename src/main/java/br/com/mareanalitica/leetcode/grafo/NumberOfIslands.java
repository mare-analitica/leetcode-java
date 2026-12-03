package br.com.mareanalitica.leetcode.grafo;

/** 200. Number of Islands: https://leetcode.com/problems/number-of-islands/ */
public class NumberOfIslands {
    public int numIslands(char[][] grid) {
        int ilhas = 0;
        for (int linha = 0; linha < grid.length; linha++) {
            for (int coluna = 0; coluna < grid[0].length; coluna++) {
                if (grid[linha][coluna] == '1') {
                    ilhas++;
                    afunda(grid, linha, coluna);
                }
            }
        }
        return ilhas;
    }

    /** Marca a ilha inteira como água, para não contar de novo. */
    private void afunda(char[][] grid, int linha, int coluna) {
        if (linha < 0 || coluna < 0 || linha >= grid.length || coluna >= grid[0].length) return;
        if (grid[linha][coluna] != '1') return;
        grid[linha][coluna] = '0';
        afunda(grid, linha + 1, coluna);
        afunda(grid, linha - 1, coluna);
        afunda(grid, linha, coluna + 1);
        afunda(grid, linha, coluna - 1);
    }
}
