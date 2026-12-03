package br.com.mareanalitica.leetcode.hash;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 49. Group Anagrams: https://leetcode.com/problems/group-anagrams/ */
public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> grupos = new HashMap<>();
        for (String palavra : strs) {
            char[] letras = palavra.toCharArray();
            Arrays.sort(letras);
            String chave = new String(letras);
            grupos.computeIfAbsent(chave, k -> new ArrayList<>()).add(palavra);
        }
        return new ArrayList<>(grupos.values());
    }
}
