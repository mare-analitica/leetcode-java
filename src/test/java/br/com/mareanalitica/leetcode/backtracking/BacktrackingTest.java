package br.com.mareanalitica.leetcode.backtracking;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.List;

class BacktrackingTest {
    @Test
    void subsets() {
        List<List<Integer>> todos = new Subsets().subsets(new int[] {1, 2, 3});
        assertEquals(8, todos.size());
        assertEquals(List.of(1, 2, 3), todos.getFirst());
        assertEquals(List.of(), todos.getLast());
    }

    @Test
    void permutations() {
        List<List<Integer>> todas = new Permutations().permute(new int[] {1, 2, 3});
        assertEquals(List.of(List.of(1, 2, 3), List.of(1, 3, 2), List.of(2, 1, 3),
                List.of(2, 3, 1), List.of(3, 1, 2), List.of(3, 2, 1)), todas);
    }

    @Test
    void combinationSum() {
        CombinationSum s = new CombinationSum();
        assertEquals(List.of(List.of(2, 2, 3), List.of(7)), s.combinationSum(new int[] {2, 3, 6, 7}, 7));
        assertEquals(List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5)), s.combinationSum(new int[] {2, 3, 5}, 8));
        assertEquals(List.of(), s.combinationSum(new int[] {2}, 1));
    }
}
