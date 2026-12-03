package br.com.mareanalitica.leetcode.comum;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/** O nó de árvore binária que o LeetCode usa nos problemas de árvore. */
public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode() {}

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    /**
     * Monta a árvore no formato dos exemplos do LeetCode, nível por nível, com null onde não há nó.
     * of(3, 9, 20, null, null, 15, 7) é a árvore do exemplo do problema 104.
     */
    public static TreeNode of(Integer... valores) {
        if (valores.length == 0 || valores[0] == null) return null;
        TreeNode raiz = new TreeNode(valores[0]);
        Queue<TreeNode> fila = new ArrayDeque<>();
        fila.add(raiz);
        int i = 1;
        while (!fila.isEmpty() && i < valores.length) {
            TreeNode no = fila.poll();
            if (i < valores.length && valores[i] != null) {
                no.left = new TreeNode(valores[i]);
                fila.add(no.left);
            }
            i++;
            if (i < valores.length && valores[i] != null) {
                no.right = new TreeNode(valores[i]);
                fila.add(no.right);
            }
            i++;
        }
        return raiz;
    }

    /** O caminho de volta: a árvore no formato do LeetCode, sem os null do fim. */
    public static List<Integer> toList(TreeNode raiz) {
        List<Integer> valores = new ArrayList<>();
        List<TreeNode> nivel = new ArrayList<>();
        nivel.add(raiz);
        while (!nivel.isEmpty()) {
            List<TreeNode> proximo = new ArrayList<>();
            for (TreeNode no : nivel) {
                if (no == null) {
                    valores.add(null);
                } else {
                    valores.add(no.val);
                    proximo.add(no.left);
                    proximo.add(no.right);
                }
            }
            nivel = proximo;
        }
        while (!valores.isEmpty() && valores.getLast() == null) {
            valores.removeLast();
        }
        return valores;
    }
}
