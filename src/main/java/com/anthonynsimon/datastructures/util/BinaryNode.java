package com.anthonynsimon.datastructures.util;

public class BinaryNode<T> {

    private T data;

    private BinaryNode<T> left;

    private BinaryNode<T> right;

    private BinaryNode<T> parent;

    public BinaryNode(T data, BinaryNode<T> parent) {
        this.data = data;
        this.parent = parent;
    }

    public T getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setData(T data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BinaryNode<T> getLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeft(BinaryNode<T> newNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BinaryNode<T> getRight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRight(BinaryNode<T> newNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BinaryNode<T> getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParent(BinaryNode<T> newParent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasAnyChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasBothChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasLeftChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasRightChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLeftChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRightChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
