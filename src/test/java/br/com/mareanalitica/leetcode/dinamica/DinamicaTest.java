package br.com.mareanalitica.leetcode.dinamica;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DinamicaTest {
    @Test
    void climbingStairs() {
        ClimbingStairs s = new ClimbingStairs();
        assertEquals(1, s.climbStairs(1));
        assertEquals(2, s.climbStairs(2));
        assertEquals(3, s.climbStairs(3));
        assertEquals(1836311903, s.climbStairs(45));
    }

    @Test
    void houseRobber() {
        HouseRobber s = new HouseRobber();
        assertEquals(4, s.rob(new int[] {1, 2, 3, 1}));
        assertEquals(12, s.rob(new int[] {2, 7, 9, 3, 1}));
        assertEquals(4, s.rob(new int[] {2, 1, 1, 2}));
    }

    @Test
    void coinChange() {
        CoinChange s = new CoinChange();
        assertEquals(3, s.coinChange(new int[] {1, 2, 5}, 11));
        assertEquals(-1, s.coinChange(new int[] {2}, 3));
        assertEquals(0, s.coinChange(new int[] {1}, 0));
    }
}
