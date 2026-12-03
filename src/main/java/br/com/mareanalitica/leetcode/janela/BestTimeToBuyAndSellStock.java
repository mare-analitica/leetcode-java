package br.com.mareanalitica.leetcode.janela;

/** 121. Best Time to Buy and Sell Stock: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/ */
public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int menorPreco = Integer.MAX_VALUE;
        int melhorLucro = 0;
        for (int preco : prices) {
            menorPreco = Math.min(menorPreco, preco);
            melhorLucro = Math.max(melhorLucro, preco - menorPreco);
        }
        return melhorLucro;
    }
}
