package br.com.mareanalitica.leetcode.heap;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

class HeapTest {
    @Test
    void kthLargestElement() {
        KthLargestElement s = new KthLargestElement();
        assertEquals(5, s.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
        assertEquals(4, s.findKthLargest(new int[] {3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
    }

    @Test
    void topKFrequentElements() {
        TopKFrequentElements s = new TopKFrequentElements();
        int[] resposta = s.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2);
        Arrays.sort(resposta);
        assertArrayEquals(new int[] {1, 2}, resposta);
        assertArrayEquals(new int[] {1}, s.topKFrequent(new int[] {1}, 1));
    }

    @Test
    void lastStoneWeight() {
        LastStoneWeight s = new LastStoneWeight();
        assertEquals(1, s.lastStoneWeight(new int[] {2, 7, 4, 1, 8, 1}));
        assertEquals(1, s.lastStoneWeight(new int[] {1}));
        assertEquals(0, s.lastStoneWeight(new int[] {3, 3}));
    }
}
