package br.com.mareanalitica.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

/** 39. Combination Sum: https://leetcode.com/problems/combination-sum/ */
public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> todas = new ArrayList<>();
        monta(candidates, 0, target, new ArrayList<>(), todas);
        return todas;
    }

    private void monta(int[] candidatos, int inicio, int falta, List<Integer> atual, List<List<Integer>> todas) {
        if (falta == 0) {
            todas.add(new ArrayList<>(atual));
            return;
        }
        for (int i = inicio; i < candidatos.length; i++) {
            if (candidatos[i] > falta) continue;
            atual.add(candidatos[i]);
            monta(candidatos, i, falta - candidatos[i], atual, todas); // i, não i + 1: pode repetir
            atual.removeLast();
        }
    }
}
