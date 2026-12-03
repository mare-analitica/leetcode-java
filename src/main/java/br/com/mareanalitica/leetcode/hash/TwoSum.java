package br.com.mareanalitica.leetcode.hash;

import java.util.HashMap;
import java.util.Map;

/** 1. Two Sum: https://leetcode.com/problems/two-sum/ */
public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indicePorValor = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer par = indicePorValor.get(target - nums[i]);
            if (par != null) return new int[] {par, i};
            indicePorValor.put(nums[i], i);
        }
        return new int[0];
    }
}
