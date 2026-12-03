package br.com.mareanalitica.leetcodeapi.solucao;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

/**
 * 1. Two Sum, a mesma solução da aula 8. A única mudança é o {@code @Service}: o Spring cria um objeto
 * desta classe e entrega a quem pedir no construtor.
 *
 * <p>Tempo O(n), memória O(n): uma passada, guardando cada valor visto com o seu índice.
 */
@Service
public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indicePorValor = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer par = indicePorValor.get(target - nums[i]);
            if (par != null) return new int[] {par, i};
            indicePorValor.put(nums[i], i);
        }
        return new int[0];
    }
}
