package br.com.mareanalitica.leetcode.arvore;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import br.com.mareanalitica.leetcode.comum.TreeNode;
import java.util.List;

class ArvoreTest {
    @Test
    void maximumDepth() {
        MaximumDepth s = new MaximumDepth();
        assertEquals(3, s.maxDepth(TreeNode.of(3, 9, 20, null, null, 15, 7)));
        assertEquals(2, s.maxDepth(TreeNode.of(1, null, 2)));
        assertEquals(0, s.maxDepth(null));
    }

    @Test
    void invertBinaryTree() {
        InvertBinaryTree s = new InvertBinaryTree();
        assertEquals(List.of(4, 7, 2, 9, 6, 3, 1), TreeNode.toList(s.invertTree(TreeNode.of(4, 2, 7, 1, 3, 6, 9))));
        assertEquals(List.of(2, 3, 1), TreeNode.toList(s.invertTree(TreeNode.of(2, 1, 3))));
    }

    @Test
    void levelOrderTraversal() {
        LevelOrderTraversal s = new LevelOrderTraversal();
        assertEquals(List.of(List.of(3), List.of(9, 20), List.of(15, 7)),
                s.levelOrder(TreeNode.of(3, 9, 20, null, null, 15, 7)));
        assertEquals(List.of(), s.levelOrder(null));
    }

    @Test
    void validateBST() {
        ValidateBST s = new ValidateBST();
        assertTrue(s.isValidBST(TreeNode.of(2, 1, 3)));
        assertFalse(s.isValidBST(TreeNode.of(5, 1, 4, null, null, 3, 6)));
        assertFalse(s.isValidBST(TreeNode.of(5, 4, 6, null, null, 3, 7)));
        assertTrue(s.isValidBST(TreeNode.of(Integer.MAX_VALUE)));
    }
}
