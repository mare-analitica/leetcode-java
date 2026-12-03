package br.com.mareanalitica.leetcode.arvore;

import br.com.mareanalitica.leetcode.comum.TreeNode;

/** 226. Invert Binary Tree: https://leetcode.com/problems/invert-binary-tree/ */
public class InvertBinaryTree {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode esquerda = invertTree(root.left);
        root.left = invertTree(root.right);
        root.right = esquerda;
        return root;
    }
}
