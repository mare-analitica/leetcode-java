package br.com.mareanalitica.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/** 46. Permutations: https://leetcode.com/problems/permutations/ */
public class Permutations {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> todas = new ArrayList<>();
        monta(nums, new boolean[nums.length], new ArrayList<>(), todas);
        return todas;
    }

    private void monta(int[] nums, boolean[] usado, List<Integer> atual, List<List<Integer>> todas) {
        if (atual.size() == nums.length) {
            todas.add(new ArrayList<>(atual));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (usado[i]) continue;
            usado[i] = true;
            atual.add(nums[i]);
            monta(nums, usado, atual, todas);
            atual.removeLast();
            usado[i] = false;
        }
    }
}
