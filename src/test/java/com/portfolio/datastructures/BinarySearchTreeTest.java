package com.portfolio.datastructures;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    @Test
    void insertSearchTraversalsAndMinMax() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) {
            assertTrue(bst.insert(v));
        }
        assertFalse(bst.insert(50)); // duplicate ignored

        assertEquals(7, bst.size());
        assertEquals(3, bst.height());
        assertEquals(20, bst.findMin());
        assertEquals(80, bst.findMax());
        assertTrue(bst.search(60));
        assertFalse(bst.search(99));

        assertEquals(List.of(20, 30, 40, 50, 60, 70, 80), bst.inorder());
        assertEquals(List.of(50, 30, 20, 40, 70, 60, 80), bst.preorder());
        assertEquals(List.of(20, 40, 30, 60, 80, 70, 50), bst.postorder());
        assertEquals(List.of(50, 30, 70, 20, 40, 60, 80), bst.levelOrder());
    }

    @Test
    void deletionHandlesLeafOneChildAndTwoChildren() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80, 65}) {
            bst.insert(v);
        }

        // Delete leaf (20)
        assertTrue(bst.delete(20));
        assertFalse(bst.search(20));

        // Delete one-child node (60 has right child 65)
        assertTrue(bst.delete(60));
        assertTrue(bst.search(65));

        // Delete two-child root (50 -> inorder successor 65)
        assertTrue(bst.delete(50));
        assertFalse(bst.delete(999));
        assertEquals(List.of(30, 40, 65, 70, 80), bst.inorder());
        assertEquals(5, bst.size());
    }

    @Test
    void emptyAndNullOperationsThrow() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        assertEquals(0, bst.height());
        assertThrows(NoSuchElementException.class, bst::findMin);
        assertThrows(NoSuchElementException.class, bst::findMax);
        assertThrows(IllegalArgumentException.class, () -> bst.insert(null));
        assertThrows(IllegalArgumentException.class, () -> bst.search(null));
        assertThrows(IllegalArgumentException.class, () -> bst.delete(null));
    }
}
