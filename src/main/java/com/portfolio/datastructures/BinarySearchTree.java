package com.portfolio.datastructures;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Generic Binary Search Tree (BST) implemented from scratch.
 * Rejects {@code null} elements and ignores duplicate insertions cleanly.
 * Supports insertion, 3-case deletion (leaf, one child, two children via inorder successor),
 * search, min/max, height (in nodes: 0 for empty, 1 for leaf), and 4 traversals.
 */
public class BinarySearchTree<T extends Comparable<T>> {

    private static final class Node<T> {
        private T value;
        private Node<T> left;
        private Node<T> right;

        private Node(T value) {
            this.value = value;
        }
    }

    private Node<T> root;
    private int size;

    /**
     * Inserts {@code value} into the BST.
     *
     * @return {@code true} if newly inserted, {@code false} if already present
     */
    public boolean insert(T value) {
        validateNotNull(value);
        if (root == null) {
            root = new Node<>(value);
            size++;
            return true;
        }
        Node<T> current = root;
        while (true) {
            int cmp = value.compareTo(current.value);
            if (cmp == 0) {
                return false;
            } else if (cmp < 0) {
                if (current.left == null) {
                    current.left = new Node<>(value);
                    size++;
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node<>(value);
                    size++;
                    return true;
                }
                current = current.right;
            }
        }
    }

    /**
     * Searches for {@code value} in the BST. Average time O(log n), worst O(n).
     */
    public boolean search(T value) {
        validateNotNull(value);
        Node<T> current = root;
        while (current != null) {
            int cmp = value.compareTo(current.value);
            if (cmp == 0) {
                return true;
            }
            current = (cmp < 0) ? current.left : current.right;
        }
        return false;
    }

    /**
     * Deletes {@code value} from the BST if present.
     *
     * @return {@code true} if found and removed
     */
    public boolean delete(T value) {
        validateNotNull(value);
        int oldSize = size;
        root = deleteRecursive(root, value);
        return size < oldSize;
    }

    private Node<T> deleteRecursive(Node<T> node, T value) {
        if (node == null) {
            return null;
        }
        int cmp = value.compareTo(node.value);
        if (cmp < 0) {
            node.left = deleteRecursive(node.left, value);
        } else if (cmp > 0) {
            node.right = deleteRecursive(node.right, value);
        } else {
            size--;
            // Case 1 & 2: zero or one child
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            // Case 3: two children - replace with inorder successor (smallest in right subtree)
            Node<T> successor = minNode(node.right);
            node.value = successor.value;
            size++; // Compensate because recursive delete of successor decrements size
            node.right = deleteRecursive(node.right, successor.value);
        }
        return node;
    }

    public T findMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("BST is empty.");
        }
        return minNode(root).value;
    }

    public T findMax() {
        if (isEmpty()) {
            throw new NoSuchElementException("BST is empty.");
        }
        Node<T> current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.value;
    }

    /**
     * Returns the height of the tree measured in nodes (0 for empty tree, 1 for single root).
     */
    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(Node<T> node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(heightRecursive(node.left), heightRecursive(node.right));
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        root = null;
        size = 0;
    }

    public List<T> inorder() {
        List<T> result = new ArrayList<>(size);
        inorderRecursive(root, result);
        return result;
    }

    public List<T> preorder() {
        List<T> result = new ArrayList<>(size);
        preorderRecursive(root, result);
        return result;
    }

    public List<T> postorder() {
        List<T> result = new ArrayList<>(size);
        postorderRecursive(root, result);
        return result;
    }

    /**
     * Performs Breadth-First Search (level-order traversal) using {@link CustomQueue}.
     */
    public List<T> levelOrder() {
        List<T> result = new ArrayList<>(size);
        if (root == null) {
            return result;
        }
        CustomQueue<Node<T>> queue = new CustomQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            Node<T> current = queue.dequeue();
            result.add(current.value);
            if (current.left != null) {
                queue.enqueue(current.left);
            }
            if (current.right != null) {
                queue.enqueue(current.right);
            }
        }
        return result;
    }

    /**
     * Renders a readable indented tree diagram for console inspection.
     */
    public String toAsciiTree() {
        if (root == null) {
            return "(empty tree)";
        }
        StringBuilder sb = new StringBuilder();
        buildAsciiTree(root, "", true, sb);
        return sb.toString().stripTrailing();
    }

    private void buildAsciiTree(Node<T> node, String prefix, boolean isTail, StringBuilder sb) {
        if (node.right != null) {
            String rightPrefix = (node == root) ? "    " : prefix + (isTail ? "|   " : "    ");
            buildAsciiTree(node.right, rightPrefix, false, sb);
        }
        sb.append(prefix)
                .append(isTail ? "\\-- " : "/-- ")
                .append(node.value)
                .append(System.lineSeparator());
        if (node.left != null) {
            String leftPrefix = (node == root) ? "    " : prefix + (isTail ? "    " : "|   ");
            buildAsciiTree(node.left, leftPrefix, true, sb);
        }
    }

    private void inorderRecursive(Node<T> node, List<T> result) {
        if (node == null) {
            return;
        }
        inorderRecursive(node.left, result);
        result.add(node.value);
        inorderRecursive(node.right, result);
    }

    private void preorderRecursive(Node<T> node, List<T> result) {
        if (node == null) {
            return;
        }
        result.add(node.value);
        preorderRecursive(node.left, result);
        preorderRecursive(node.right, result);
    }

    private void postorderRecursive(Node<T> node, List<T> result) {
        if (node == null) {
            return;
        }
        postorderRecursive(node.left, result);
        postorderRecursive(node.right, result);
        result.add(node.value);
    }

    private Node<T> minNode(Node<T> node) {
        Node<T> current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    private void validateNotNull(T value) {
        if (value == null) {
            throw new IllegalArgumentException("BST does not allow null values.");
        }
    }
}
