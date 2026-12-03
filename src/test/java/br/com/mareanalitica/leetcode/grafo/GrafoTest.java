package br.com.mareanalitica.leetcode.grafo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GrafoTest {
    @Test
    void numberOfIslands() {
        NumberOfIslands s = new NumberOfIslands();
        char[][] umaIlha = {
            "11110".toCharArray(),
            "11010".toCharArray(),
            "11000".toCharArray(),
            "00000".toCharArray(),
        };
        assertEquals(1, s.numIslands(umaIlha));
        char[][] tresIlhas = {
            "11000".toCharArray(),
            "11000".toCharArray(),
            "00100".toCharArray(),
            "00011".toCharArray(),
        };
        assertEquals(3, s.numIslands(tresIlhas));
    }

    @Test
    void rottingOranges() {
        RottingOranges s = new RottingOranges();
        assertEquals(4, s.orangesRotting(new int[][] {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}));
        assertEquals(-1, s.orangesRotting(new int[][] {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}));
        assertEquals(0, s.orangesRotting(new int[][] {{0, 2}}));
    }

    @Test
    void courseSchedule() {
        CourseSchedule s = new CourseSchedule();
        assertTrue(s.canFinish(2, new int[][] {{1, 0}}));
        assertFalse(s.canFinish(2, new int[][] {{1, 0}, {0, 1}}));
        assertTrue(s.canFinish(3, new int[][] {}));
    }
}
