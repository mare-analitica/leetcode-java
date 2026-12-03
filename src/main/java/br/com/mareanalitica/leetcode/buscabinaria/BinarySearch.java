package br.com.mareanalitica.leetcode.buscabinaria;

/** 704. Binary Search: https://leetcode.com/problems/binary-search/ */
public class BinarySearch {
    public int search(int[] nums, int target) {
        int esquerda = 0;
        int direita = nums.length - 1;
        while (esquerda <= direita) {
            int meio = esquerda + (direita - esquerda) / 2;
            if (nums[meio] == target) return meio;
            if (nums[meio] < target) esquerda = meio + 1;
            else direita = meio - 1;
        }
        return -1;
    }
}
