package com.anthonynsimon.datastructures;

import java.util.Arrays;

public class DynamicArray<E> {

    private final int growthFactor = 2;

    protected int size;

    protected E[] data;

    public DynamicArray(int initialCapacity) {
        this.size = 0;
        // It is safe to suppress unchecked exception because the array we're creating
        // is of the same type as the one passed.
        @SuppressWarnings("unchecked")
        E[] array = (E[]) new Object[initialCapacity];
        this.data = array;
    }

    public void add(E item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E get(int index) throws IndexOutOfBoundsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(int index, E item) throws IndexOutOfBoundsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int capacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isOutOfBounds(int index) {
        return index < 0 || index > capacity() - 1;
    }

    private void ensureCapacity() {
        if (capacity() < size() + 1) {
            int newCapacity = capacity() * this.growthFactor;
            this.data = Arrays.copyOf(this.data, newCapacity);
        }
    }
}
