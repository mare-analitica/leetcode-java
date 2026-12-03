package br.com.mareanalitica.leetcode.dinamica;

/** 198. House Robber: https://leetcode.com/problems/house-robber/ */
public class HouseRobber {
    public int rob(int[] nums) {
        int semAnterior = 0; // melhor total até a casa i-2
        int comAnterior = 0; // melhor total até a casa i-1
        for (int valor : nums) {
            int atual = Math.max(comAnterior, semAnterior + valor);
            semAnterior = comAnterior;
            comAnterior = atual;
        }
        return comAnterior;
    }
}
