package br.com.mareanalitica.leetcode.hash;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class HashTest {
    @Test
    void twoSum() {
        TwoSum s = new TwoSum();
        assertArrayEquals(new int[] {0, 1}, s.twoSum(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {1, 2}, s.twoSum(new int[] {3, 2, 4}, 6));
        assertArrayEquals(new int[] {0, 1}, s.twoSum(new int[] {3, 3}, 6));
    }

    @Test
    void validAnagram() {
        ValidAnagram s = new ValidAnagram();
        assertTrue(s.isAnagram("anagram", "nagaram"));
        assertFalse(s.isAnagram("rat", "car"));
        assertFalse(s.isAnagram("ab", "a"));
    }

    @Test
    void groupAnagrams() {
        List<List<String>> grupos = new GroupAnagrams().groupAnagrams(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"});
        List<String> normal = grupos.stream()
                .map(g -> g.stream().sorted().toList().toString())
                .sorted(Comparator.naturalOrder())
                .toList();
        assertEquals(Arrays.asList("[ate, eat, tea]", "[bat]", "[nat, tan]"), normal);
    }
}
