package br.com.mareanalitica.leetcode.doisponteiros;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** 15. 3Sum: https://leetcode.com/problems/3sum/ */
public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> trios = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int esquerda = i + 1;
            int direita = nums.length - 1;
            while (esquerda < direita) {
                int soma = nums[i] + nums[esquerda] + nums[direita];
                if (soma < 0) {
                    esquerda++;
                } else if (soma > 0) {
                    direita--;
                } else {
                    trios.add(List.of(nums[i], nums[esquerda], nums[direita]));
                    esquerda++;
                    while (esquerda < direita && nums[esquerda] == nums[esquerda - 1]) esquerda++;
                    direita--;
                }
            }
        }
        return trios;
    }
}
