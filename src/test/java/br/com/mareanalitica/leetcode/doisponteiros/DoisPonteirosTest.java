package br.com.mareanalitica.leetcode.doisponteiros;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.List;

class DoisPonteirosTest {
    @Test
    void validPalindrome() {
        ValidPalindrome s = new ValidPalindrome();
        assertTrue(s.isPalindrome("A man, a plan, a canal: Panama"));
        assertFalse(s.isPalindrome("race a car"));
        assertTrue(s.isPalindrome(" "));
        assertFalse(s.isPalindrome("0P"));
    }

    @Test
    void twoSumII() {
        TwoSumII s = new TwoSumII();
        assertArrayEquals(new int[] {1, 2}, s.twoSum(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {1, 3}, s.twoSum(new int[] {2, 3, 4}, 6));
        assertArrayEquals(new int[] {1, 2}, s.twoSum(new int[] {-1, 0}, -1));
    }

    @Test
    void containerWithMostWater() {
        ContainerWithMostWater s = new ContainerWithMostWater();
        assertEquals(49, s.maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}));
        assertEquals(1, s.maxArea(new int[] {1, 1}));
    }

    @Test
    void threeSum() {
        ThreeSum s = new ThreeSum();
        assertEquals(List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)), s.threeSum(new int[] {-1, 0, 1, 2, -1, -4}));
        assertEquals(List.of(), s.threeSum(new int[] {0, 1, 1}));
        assertEquals(List.of(List.of(0, 0, 0)), s.threeSum(new int[] {0, 0, 0, 0}));
    }
}
