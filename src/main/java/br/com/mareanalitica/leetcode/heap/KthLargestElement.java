package br.com.mareanalitica.leetcode.heap;

import java.util.PriorityQueue;

/** 215. Kth Largest Element in an Array: https://leetcode.com/problems/kth-largest-element-in-an-array/ */
public class KthLargestElement {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> maiores = new PriorityQueue<>(); // heap de mínimo
        for (int n : nums) {
            maiores.add(n);
            if (maiores.size() > k) maiores.poll();
        }
        return maiores.peek();
    }
}
