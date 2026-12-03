package br.com.mareanalitica.leetcode.pilha;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PilhaTest {
    @Test
    void validParentheses() {
        ValidParentheses s = new ValidParentheses();
        assertTrue(s.isValid("()"));
        assertTrue(s.isValid("()[]{}"));
        assertFalse(s.isValid("(]"));
        assertTrue(s.isValid("([])"));
        assertFalse(s.isValid("(("));
        assertFalse(s.isValid("]"));
    }

    @Test
    void minStack() {
        MinStack pilha = new MinStack();
        pilha.push(-2);
        pilha.push(0);
        pilha.push(-3);
        assertEquals(-3, pilha.getMin());
        pilha.pop();
        assertEquals(0, pilha.top());
        assertEquals(-2, pilha.getMin());
    }

    @Test
    void dailyTemperatures() {
        DailyTemperatures s = new DailyTemperatures();
        assertArrayEquals(new int[] {1, 1, 4, 2, 1, 1, 0, 0}, s.dailyTemperatures(new int[] {73, 74, 75, 71, 69, 72, 76, 73}));
        assertArrayEquals(new int[] {1, 1, 1, 0}, s.dailyTemperatures(new int[] {30, 40, 50, 60}));
    }
}
