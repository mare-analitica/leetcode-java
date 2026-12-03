package br.com.mareanalitica.leetcode.hash;

/** 242. Valid Anagram: https://leetcode.com/problems/valid-anagram/ */
public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] contagem = new int[26];
        for (int i = 0; i < s.length(); i++) {
            contagem[s.charAt(i) - 'a']++;
            contagem[t.charAt(i) - 'a']--;
        }
        for (int c : contagem) {
            if (c != 0) return false;
        }
        return true;
    }
}
