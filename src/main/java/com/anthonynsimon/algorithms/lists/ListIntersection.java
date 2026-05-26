package com.anthonynsimon.algorithms.lists;

import com.anthonynsimon.datastructures.util.SinglyNode;

public final class ListIntersection<E> {

    // Returns the node where two singly linked lists intersect, if any
    // Time complexity O(N + M), space: O(1)
    public SinglyNode<E> getIntersectionNode(SinglyNode<E> headListA, SinglyNode<E> headListB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Traverses the list until last node is found while counting
    // the number of nodes touched
    private Result<E> getLastNodeAndSize(SinglyNode<E> start) {
        if (start == null) {
            return new Result<>(null, 0);
        }
        int size = 1;
        SinglyNode<E> current = start;
        while (current.getNext() != null) {
            current = current.getNext();
            size++;
        }
        return new Result<>(current, size);
    }

    // Helper class for finding last node of list while counting
    // the number of nodes touched
    class Result<E> {

        SinglyNode<E> node;

        int size;

        public Result(SinglyNode<E> node, int size) {
            this.node = node;
            this.size = size;
        }
    }
}
