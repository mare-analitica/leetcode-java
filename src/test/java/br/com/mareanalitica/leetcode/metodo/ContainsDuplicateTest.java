package br.com.mareanalitica.leetcode.metodo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContainsDuplicateTest {
    private final ContainsDuplicate s = new ContainsDuplicate();

    @Test
    void asTresVersoesConcordam() {
        int[][] casos = {{1, 2, 3, 1}, {1, 2, 3, 4}, {1, 1, 1, 3, 3, 4, 3, 2, 4, 2}, {}, {7}};
        boolean[] esperado = {true, false, true, false, false};
        for (int i = 0; i < casos.length; i++) {
            assertEquals(esperado[i], s.forcaBruta(casos[i].clone()));
            assertEquals(esperado[i], s.ordenando(casos[i].clone()));
            assertEquals(esperado[i], s.containsDuplicate(casos[i].clone()));
        }
    }
}
