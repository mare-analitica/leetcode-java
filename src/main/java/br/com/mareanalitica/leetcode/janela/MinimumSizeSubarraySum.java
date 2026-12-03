package br.com.mareanalitica.leetcode.janela;

/** 209. Minimum Size Subarray Sum: https://leetcode.com/problems/minimum-size-subarray-sum/ */
public class MinimumSizeSubarraySum {
    public int minSubArrayLen(int target, int[] nums) {
        int inicio = 0;
        int soma = 0;
        int menor = Integer.MAX_VALUE;
        for (int fim = 0; fim < nums.length; fim++) {
            soma += nums[fim];
            while (soma >= target) {
                menor = Math.min(menor, fim - inicio + 1);
                soma -= nums[inicio];
                inicio++;
            }
        }
        return menor == Integer.MAX_VALUE ? 0 : menor;
    }
}
