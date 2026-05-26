package com.anthonynsimon.algorithms.trees;

import com.anthonynsimon.datastructures.BinarySearchTree;
import com.anthonynsimon.datastructures.util.BinaryNode;

public final class SuccessorFinder<T extends Comparable<T>> {

    public T findSuccessorOf(T value, BinarySearchTree<T> tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Binary Search for a node in the tree (if exists)
    private BinaryNode<T> findNodeWithKey(T key, BinarySearchTree<T> tree) {
        BinaryNode<T> root = tree.getRootNode();
        if (root == null) {
            return null;
        }
        BinaryNode<T> current = root;
        while (current != null) {
            int comparison = key.compareTo(current.getData());
            if (comparison == 0) {
                return current;
            } else if (comparison > 0) {
                current = current.getRight();
            } else {
                current = current.getLeft();
            }
        }
        return null;
    }

    private BinaryNode<T> getLeftmostNode(BinaryNode<T> node) {
        if (node == null) {
            return null;
        }
        while (node.hasLeftChild()) {
            node = node.getLeft();
        }
        return node;
    }
}
