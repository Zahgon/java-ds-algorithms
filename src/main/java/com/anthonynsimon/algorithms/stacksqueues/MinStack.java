package com.anthonynsimon.algorithms.stacksqueues;

import com.anthonynsimon.datastructures.Stack;
import java.util.EmptyStackException;

public final class MinStack<T extends Comparable<T>> {

    // Keep two stacks, one for the data and one for the current min
    // Keeps a history of min elements so we always have O(1) time complexity
    // for the push, pop and min methods as we don't have to search for the next
    // min every time we pop a data element which is also a min.
    private Stack<T> dataStack;

    private Stack<T> minStack;

    public MinStack() {
        this.dataStack = new Stack<>();
        this.minStack = new Stack<>();
    }

    public void push(T item) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T pop() throws EmptyStackException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T min() throws EmptyStackException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
