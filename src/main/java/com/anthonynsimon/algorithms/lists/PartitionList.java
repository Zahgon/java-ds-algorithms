package com.anthonynsimon.algorithms.lists;

public final class PartitionList {

    // Partitions the list so that all elements smaller than
    // the pivot appear before any other element.
    // Unstable, order is not guaranteed
    public Node partition(Node head, int pivot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void traverse(Node head) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Helper class
    static class Node {

        public int value;

        public Node next;

        public Node(int value) {
            this.value = value;
            this.next = null;
        }
    }
}
