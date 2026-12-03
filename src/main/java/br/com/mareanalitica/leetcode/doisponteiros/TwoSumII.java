package br.com.mareanalitica.leetcode.doisponteiros;

/** 167. Two Sum II - Input Array Is Sorted: https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/ */
public class TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        int esquerda = 0;
        int direita = numbers.length - 1;
        while (esquerda < direita) {
            int soma = numbers[esquerda] + numbers[direita];
            if (soma == target) return new int[] {esquerda + 1, direita + 1};
            if (soma < target) esquerda++;
            else direita--;
        }
        return new int[0];
    }
}
