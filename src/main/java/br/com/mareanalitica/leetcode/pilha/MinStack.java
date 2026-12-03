package br.com.mareanalitica.leetcode.pilha;

import java.util.ArrayDeque;
import java.util.Deque;

/** 155. Min Stack: https://leetcode.com/problems/min-stack/ */
public class MinStack {
    private final Deque<Integer> valores = new ArrayDeque<>();
    private final Deque<Integer> minimos = new ArrayDeque<>();

    public void push(int val) {
        valores.push(val);
        minimos.push(minimos.isEmpty() ? val : Math.min(val, minimos.peek()));
    }

    public void pop() {
        valores.pop();
        minimos.pop();
    }

    public int top() {
        return valores.peek();
    }

    public int getMin() {
        return minimos.peek();
    }
}
