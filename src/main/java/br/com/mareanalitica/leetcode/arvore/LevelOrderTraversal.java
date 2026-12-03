package br.com.mareanalitica.leetcode.arvore;

import br.com.mareanalitica.leetcode.comum.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/** 102. Binary Tree Level Order Traversal: https://leetcode.com/problems/binary-tree-level-order-traversal/ */
public class LevelOrderTraversal {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> niveis = new ArrayList<>();
        if (root == null) return niveis;
        Queue<TreeNode> fila = new ArrayDeque<>();
        fila.add(root);
        while (!fila.isEmpty()) {
            int tamanho = fila.size();
            List<Integer> nivel = new ArrayList<>();
            for (int i = 0; i < tamanho; i++) {
                TreeNode no = fila.poll();
                nivel.add(no.val);
                if (no.left != null) fila.add(no.left);
                if (no.right != null) fila.add(no.right);
            }
            niveis.add(nivel);
        }
        return niveis;
    }
}
