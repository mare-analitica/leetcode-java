package br.com.mareanalitica.leetcode.heap;

import java.util.Collections;
import java.util.PriorityQueue;

/** 1046. Last Stone Weight: https://leetcode.com/problems/last-stone-weight/ */
public class LastStoneWeight {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pedras = new PriorityQueue<>(Collections.reverseOrder()); // heap de máximo
        for (int s : stones) pedras.add(s);
        while (pedras.size() > 1) {
            int maior = pedras.poll();
            int segunda = pedras.poll();
            if (maior != segunda) pedras.add(maior - segunda);
        }
        return pedras.isEmpty() ? 0 : pedras.peek();
    }
}
