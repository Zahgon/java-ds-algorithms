package com.anthonynsimon.datastructures;

import com.anthonynsimon.datastructures.util.SinglyNode;
import java.util.EmptyStackException;

public class Stack<E> {

    protected int size;

    protected SinglyNode<E> top;

    public Stack() {
        this.size = 0;
        this.top = null;
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void push(E data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E pop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString(String glue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
