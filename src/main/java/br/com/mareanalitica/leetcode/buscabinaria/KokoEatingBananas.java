package br.com.mareanalitica.leetcode.buscabinaria;

/** 875. Koko Eating Bananas: https://leetcode.com/problems/koko-eating-bananas/ */
public class KokoEatingBananas {
    public int minEatingSpeed(int[] piles, int h) {
        int esquerda = 1;
        int direita = 0;
        for (int pilha : piles) direita = Math.max(direita, pilha);
        while (esquerda < direita) {
            int velocidade = esquerda + (direita - esquerda) / 2;
            if (horas(piles, velocidade) <= h) direita = velocidade;
            else esquerda = velocidade + 1;
        }
        return esquerda;
    }

    private long horas(int[] piles, int velocidade) {
        long total = 0;
        for (int pilha : piles) {
            total += (pilha + velocidade - 1) / velocidade;
        }
        return total;
    }
}
