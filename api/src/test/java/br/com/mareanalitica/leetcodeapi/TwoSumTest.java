package br.com.mareanalitica.leetcodeapi;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import br.com.mareanalitica.leetcodeapi.solucao.TwoSum;

/** A solução continua sendo uma classe comum: dá para testar sem subir o Spring. */
class TwoSumTest {

    private final TwoSum solucao = new TwoSum();

    @Test
    void exemplosDoEnunciado() {
        assertThat(solucao.twoSum(new int[] {2, 7, 11, 15}, 9)).containsExactly(0, 1);
        assertThat(solucao.twoSum(new int[] {3, 2, 4}, 6)).containsExactly(1, 2);
        assertThat(solucao.twoSum(new int[] {3, 3}, 6)).containsExactly(0, 1);
    }

    @Test
    void negativos() {
        assertThat(solucao.twoSum(new int[] {-3, 4, 3, 90}, 0)).containsExactly(0, 2);
    }
}
