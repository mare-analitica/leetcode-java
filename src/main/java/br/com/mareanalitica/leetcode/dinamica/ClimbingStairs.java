package br.com.mareanalitica.leetcode.dinamica;

/** 70. Climbing Stairs: https://leetcode.com/problems/climbing-stairs/ */
public class ClimbingStairs {
    public int climbStairs(int n) {
        int doisAtras = 1; // jeitos de chegar ao degrau 0
        int umAtras = 1;   // jeitos de chegar ao degrau 1
        for (int degrau = 2; degrau <= n; degrau++) {
            int atual = umAtras + doisAtras;
            doisAtras = umAtras;
            umAtras = atual;
        }
        return umAtras;
    }
}
