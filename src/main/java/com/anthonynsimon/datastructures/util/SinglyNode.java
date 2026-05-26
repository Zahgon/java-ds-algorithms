package com.anthonynsimon.datastructures.util;

public class SinglyNode<T> {

    private T data;

    private SinglyNode<T> next;

    public SinglyNode(T data) {
        this.data = data;
        this.next = null;
    }

    public SinglyNode(T data, SinglyNode<T> next) {
        this.data = data;
        this.next = next;
    }

    public T getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setData(T data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SinglyNode<T> getNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNext(SinglyNode<T> next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
