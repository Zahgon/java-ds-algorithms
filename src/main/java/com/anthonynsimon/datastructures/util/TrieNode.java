package com.anthonynsimon.datastructures.util;

public class TrieNode<T> {

    private TrieNode<T>[] children;

    private T value;

    public TrieNode(int size) {
        // It is safe to suppress warning because it is of the same time as passed.
        @SuppressWarnings("unchecked")
        TrieNode<T>[] children = (TrieNode<T>[]) new TrieNode[size];
        this.children = children;
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrieNode<T>[] getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrieNode<T> getChild(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChild(int index, TrieNode<T> child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
