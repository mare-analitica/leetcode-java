package br.com.mareanalitica.leetcode.buscabinaria;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BuscaBinariaTest {
    @Test
    void binarySearch() {
        BinarySearch s = new BinarySearch();
        assertEquals(4, s.search(new int[] {-1, 0, 3, 5, 9, 12}, 9));
        assertEquals(-1, s.search(new int[] {-1, 0, 3, 5, 9, 12}, 2));
        assertEquals(0, s.search(new int[] {5}, 5));
    }

    @Test
    void searchRotatedSortedArray() {
        SearchRotatedSortedArray s = new SearchRotatedSortedArray();
        assertEquals(4, s.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0));
        assertEquals(-1, s.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 3));
        assertEquals(-1, s.search(new int[] {1}, 0));
        assertEquals(1, s.search(new int[] {3, 1}, 1));
    }

    @Test
    void kokoEatingBananas() {
        KokoEatingBananas s = new KokoEatingBananas();
        assertEquals(4, s.minEatingSpeed(new int[] {3, 6, 7, 11}, 8));
        assertEquals(30, s.minEatingSpeed(new int[] {30, 11, 23, 4, 20}, 5));
        assertEquals(23, s.minEatingSpeed(new int[] {30, 11, 23, 4, 20}, 6));
        assertEquals(3, s.minEatingSpeed(new int[] {805306368, 805306368, 805306368}, 1000000000));
    }
}
