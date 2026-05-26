package com.anthonynsimon.datastructures;

// Manages N stacks in an array, each with equal currentCapacity
public final class MultiStackArray<T> {

    private int stackCount;

    private int stackCapacity;

    private T[] data;

    private int[] topIndices;

    public MultiStackArray(int numberOfStacks, int stackCapacity) {
        if (numberOfStacks < 0 || stackCapacity < 0) {
            throw new IndexOutOfBoundsException("MultiStack must be of at least 1 stack with 1 slot currentCapacity");
        }
        this.stackCount = numberOfStacks;
        this.stackCapacity = stackCapacity;
        this.topIndices = new int[numberOfStacks];
        // It is safe to suppress unchecked exception because the array we're creating
        // is of the same type as the one passed.
        @SuppressWarnings("unchecked")
        T[] // Create the array that will hold as the stacks
        data = (T[]) new Object[numberOfStacks * stackCapacity];
        this.data = data;
    }

    // Pushes new data to stack at given index if not full
    public void push(int stackIndex, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns data at top of stack with given index after removing it
    public T pop(int stackIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns data at top of stack with given index
    public T peek(int stackIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns number of elements held by stack with given index
    public int sizeOfStack(int stackIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns number of stacks being held in array
    public int stackCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int getTopIndexForStack(int stackIndex) {
        // Calculates the starting index for each stack and
        // adds the current top index for that stack as an offset
        //
        // For ex. if we have 2 stacks of each 256 slots, then stack '1'
        // starts at index "currentCapacity * stack index"
        return this.topIndices[stackIndex] + stackIndex * this.stackCapacity;
    }

    private boolean isStackFull(int stackIndex) {
        return this.topIndices[stackIndex] >= this.stackCapacity;
    }

    private boolean isStackEmpty(int stackIndex) {
        return this.topIndices[stackIndex] == 0;
    }

    private boolean isOutOfBounds(int stackIndex) {
        return stackIndex < 0 || stackIndex >= this.stackCapacity;
    }
}
