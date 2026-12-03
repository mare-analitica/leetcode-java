package br.com.mareanalitica.leetcode.doisponteiros;

/** 125. Valid Palindrome: https://leetcode.com/problems/valid-palindrome/ */
public class ValidPalindrome {
    public boolean isPalindrome(String s) {
        int esquerda = 0;
        int direita = s.length() - 1;
        while (esquerda < direita) {
            char a = s.charAt(esquerda);
            char b = s.charAt(direita);
            if (!Character.isLetterOrDigit(a)) {
                esquerda++;
            } else if (!Character.isLetterOrDigit(b)) {
                direita--;
            } else {
                if (Character.toLowerCase(a) != Character.toLowerCase(b)) return false;
                esquerda++;
                direita--;
            }
        }
        return true;
    }
}
