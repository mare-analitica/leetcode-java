package br.com.mareanalitica.leetcode.pilha;

import java.util.ArrayDeque;
import java.util.Deque;

/** 739. Daily Temperatures: https://leetcode.com/problems/daily-temperatures/ */
public class DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] espera = new int[temperatures.length];
        Deque<Integer> diasSemResposta = new ArrayDeque<>();
        for (int dia = 0; dia < temperatures.length; dia++) {
            while (!diasSemResposta.isEmpty() && temperatures[diasSemResposta.peek()] < temperatures[dia]) {
                int anterior = diasSemResposta.pop();
                espera[anterior] = dia - anterior;
            }
            diasSemResposta.push(dia);
        }
        return espera;
    }
}
