package br.com.mareanalitica.leetcode.janela;

import java.util.HashMap;
import java.util.Map;

/** 3. Longest Substring Without Repeating Characters: https://leetcode.com/problems/longest-substring-without-repeating-characters/ */
public class LongestSubstringWithoutRepeating {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> ultimaPosicao = new HashMap<>();
        int inicio = 0;
        int melhor = 0;
        for (int fim = 0; fim < s.length(); fim++) {
            char c = s.charAt(fim);
            Integer anterior = ultimaPosicao.get(c);
            if (anterior != null && anterior >= inicio) {
                inicio = anterior + 1;
            }
            ultimaPosicao.put(c, fim);
            melhor = Math.max(melhor, fim - inicio + 1);
        }
        return melhor;
    }
}
