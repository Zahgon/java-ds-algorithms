package com.anthonynsimon.datastructures;

import com.anthonynsimon.datastructures.util.SinglyNode;

public class Queue<E> {

    protected int size;

    protected SinglyNode<E> head;

    protected SinglyNode<E> tail;

    public Queue() {
        this.size = 0;
        this.head = null;
        this.tail = null;
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Append element to the tail (back) of the queue.
    // Move tail pointer to this new element.
    public void enqueue(E item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Pop and return element from the head (front) of the queue.
    // Move head pointer to next element in line.
    public E dequeue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
