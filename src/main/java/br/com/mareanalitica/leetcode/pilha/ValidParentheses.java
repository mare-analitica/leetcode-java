package br.com.mareanalitica.leetcode.pilha;

import java.util.ArrayDeque;
import java.util.Deque;

/** 20. Valid Parentheses: https://leetcode.com/problems/valid-parentheses/ */
public class ValidParentheses {
    public boolean isValid(String s) {
        Deque<Character> pilha = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(' -> pilha.push(')');
                case '[' -> pilha.push(']');
                case '{' -> pilha.push('}');
                default -> {
                    if (pilha.isEmpty() || pilha.pop() != c) return false;
                }
            }
        }
        return pilha.isEmpty();
    }
}
