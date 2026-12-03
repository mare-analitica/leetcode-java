package br.com.mareanalitica.leetcode.heap;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/** 347. Top K Frequent Elements: https://leetcode.com/problems/top-k-frequent-elements/ */
public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencia = new HashMap<>();
        for (int n : nums) frequencia.merge(n, 1, Integer::sum);

        PriorityQueue<Integer> topo = new PriorityQueue<>((a, b) -> frequencia.get(a) - frequencia.get(b));
        for (int n : frequencia.keySet()) {
            topo.add(n);
            if (topo.size() > k) topo.poll();
        }

        int[] resposta = new int[k];
        for (int i = k - 1; i >= 0; i--) resposta[i] = topo.poll();
        return resposta;
    }
}
