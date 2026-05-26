package com.anthonynsimon.datastructures;

import com.anthonynsimon.datastructures.util.SinglyNode;

public class LinkedList<E> {

    protected int size;

    protected SinglyNode<E> head;

    public LinkedList() {
        this.size = 0;
        this.head = null;
    }

    public LinkedList(E item) {
        append(item);
    }

    public void build(E[] items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void append(E item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E get(int index) throws IndexOutOfBoundsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(int index, E item) throws IndexOutOfBoundsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insert(int index, E item) throws IndexOutOfBoundsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(int index) throws IndexOutOfBoundsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(E item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E pop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E getLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString(String glue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isOutOfRange(int index) {
        return index < 0 || size() <= index;
    }

    private SinglyNode<E> getNodeAtIndex(int index) {
        int i = 0;
        SinglyNode<E> current = this.head;
        while (current != null) {
            if (i == index) {
                return current;
            }
            current = current.getNext();
            i++;
        }
        return null;
    }
}
