package com.anthonynsimon.datastructures;

import com.anthonynsimon.datastructures.util.HeapNode;

public class PriorityQueue<T> {

    protected HeapNode<T>[] heap;

    protected int size;

    protected int maxCapacity;

    public PriorityQueue() {
        this(256);
    }

    public PriorityQueue(int[] priorities, T[] data) {
        this(data.length);
        for (int i = 0; i < data.length; i++) {
            insert(priorities[i], data[i]);
        }
    }

    public PriorityQueue(int maxCapacity) {
        this.maxCapacity = maxCapacity;
        // It is safe to suppress unchecked exception because the array we're creating
        // is of the same type as the one passed.
        @SuppressWarnings("unchecked")
        HeapNode<T>[] heap = (HeapNode<T>[]) new HeapNode[maxCapacity];
        this.heap = heap;
        size = 0;
    }

    public void insert(int priority, T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T peekMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T removeMin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void percolateUp(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void percolateDown(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void swap(int indexA, int indexB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getIndexAtLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getParentIndex(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getLeftChildIndex(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getRightChildIndex(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getMinChildIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
