package br.com.mareanalitica.leetcode.buscabinaria;

/** 33. Search in Rotated Sorted Array: https://leetcode.com/problems/search-in-rotated-sorted-array/ */
public class SearchRotatedSortedArray {
    public int search(int[] nums, int target) {
        int esquerda = 0;
        int direita = nums.length - 1;
        while (esquerda <= direita) {
            int meio = esquerda + (direita - esquerda) / 2;
            if (nums[meio] == target) return meio;
            if (nums[esquerda] <= nums[meio]) {
                // a metade da esquerda está em ordem
                if (nums[esquerda] <= target && target < nums[meio]) direita = meio - 1;
                else esquerda = meio + 1;
            } else {
                // a metade da direita está em ordem
                if (nums[meio] < target && target <= nums[direita]) esquerda = meio + 1;
                else direita = meio - 1;
            }
        }
        return -1;
    }
}
