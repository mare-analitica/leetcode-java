package br.com.mareanalitica.leetcode.dinamica;

import java.util.Arrays;

/** 322. Coin Change: https://leetcode.com/problems/coin-change/ */
public class CoinChange {
    public int coinChange(int[] coins, int amount) {
        int impossivel = amount + 1;
        int[] menor = new int[amount + 1];
        Arrays.fill(menor, impossivel);
        menor[0] = 0;
        for (int valor = 1; valor <= amount; valor++) {
            for (int moeda : coins) {
                if (moeda <= valor) {
                    menor[valor] = Math.min(menor[valor], menor[valor - moeda] + 1);
                }
            }
        }
        return menor[amount] == impossivel ? -1 : menor[amount];
    }
}
