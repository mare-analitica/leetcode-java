package br.com.mareanalitica.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/** 78. Subsets: https://leetcode.com/problems/subsets/ */
public class Subsets {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> todos = new ArrayList<>();
        monta(nums, 0, new ArrayList<>(), todos);
        return todos;
    }

    private void monta(int[] nums, int i, List<Integer> atual, List<List<Integer>> todos) {
        if (i == nums.length) {
            todos.add(new ArrayList<>(atual));
            return;
        }
        atual.add(nums[i]);               // com nums[i]
        monta(nums, i + 1, atual, todos);
        atual.removeLast();               // desfaz a escolha
        monta(nums, i + 1, atual, todos); // sem nums[i]
    }
}
