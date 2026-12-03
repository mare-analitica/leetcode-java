package br.com.mareanalitica.leetcode.doisponteiros;

/** 11. Container With Most Water: https://leetcode.com/problems/container-with-most-water/ */
public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int esquerda = 0;
        int direita = height.length - 1;
        int melhor = 0;
        while (esquerda < direita) {
            int altura = Math.min(height[esquerda], height[direita]);
            melhor = Math.max(melhor, altura * (direita - esquerda));
            if (height[esquerda] < height[direita]) esquerda++;
            else direita--;
        }
        return melhor;
    }
}
