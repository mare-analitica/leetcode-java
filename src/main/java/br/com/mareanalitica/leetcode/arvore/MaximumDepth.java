package br.com.mareanalitica.leetcode.arvore;

import br.com.mareanalitica.leetcode.comum.TreeNode;

/** 104. Maximum Depth of Binary Tree: https://leetcode.com/problems/maximum-depth-of-binary-tree/ */
public class MaximumDepth {
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
