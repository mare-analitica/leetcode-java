package br.com.mareanalitica.leetcode.arvore;

import br.com.mareanalitica.leetcode.comum.TreeNode;

/** 98. Validate Binary Search Tree: https://leetcode.com/problems/validate-binary-search-tree/ */
public class ValidateBST {
    public boolean isValidBST(TreeNode root) {
        return valida(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean valida(TreeNode no, long minimo, long maximo) {
        if (no == null) return true;
        if (no.val <= minimo || no.val >= maximo) return false;
        return valida(no.left, minimo, no.val) && valida(no.right, no.val, maximo);
    }
}
