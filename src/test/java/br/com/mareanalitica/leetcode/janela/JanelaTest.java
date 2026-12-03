package br.com.mareanalitica.leetcode.janela;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class JanelaTest {
    @Test
    void bestTimeToBuyAndSellStock() {
        BestTimeToBuyAndSellStock s = new BestTimeToBuyAndSellStock();
        assertEquals(5, s.maxProfit(new int[] {7, 1, 5, 3, 6, 4}));
        assertEquals(0, s.maxProfit(new int[] {7, 6, 4, 3, 1}));
    }

    @Test
    void longestSubstringWithoutRepeating() {
        LongestSubstringWithoutRepeating s = new LongestSubstringWithoutRepeating();
        assertEquals(3, s.lengthOfLongestSubstring("abcabcbb"));
        assertEquals(1, s.lengthOfLongestSubstring("bbbbb"));
        assertEquals(3, s.lengthOfLongestSubstring("pwwkew"));
        assertEquals(0, s.lengthOfLongestSubstring(""));
        assertEquals(2, s.lengthOfLongestSubstring("abba"));
    }

    @Test
    void minimumSizeSubarraySum() {
        MinimumSizeSubarraySum s = new MinimumSizeSubarraySum();
        assertEquals(2, s.minSubArrayLen(7, new int[] {2, 3, 1, 2, 4, 3}));
        assertEquals(1, s.minSubArrayLen(4, new int[] {1, 4, 4}));
        assertEquals(0, s.minSubArrayLen(11, new int[] {1, 1, 1, 1, 1, 1, 1, 1}));
    }
}
