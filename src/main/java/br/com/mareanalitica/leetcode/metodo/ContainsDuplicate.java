package br.com.mareanalitica.leetcode.metodo;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** 217. Contains Duplicate: https://leetcode.com/problems/contains-duplicate/ */
public class ContainsDuplicate {

    /** Compara cada par. O(n²) de tempo, O(1) de memória. */
    public boolean forcaBruta(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) return true;
            }
        }
        return false;
    }

    /** Ordena e olha os vizinhos. O(n log n) de tempo. Altera o array recebido. */
    public boolean ordenando(int[] nums) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) return true;
        }
        return false;
    }

    /** Guarda o que já viu num conjunto. O(n) de tempo, O(n) de memória. */
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> vistos = new HashSet<>();
        for (int n : nums) {
            if (!vistos.add(n)) return true;
        }
        return false;
    }
}
