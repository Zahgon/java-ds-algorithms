package com.anthonynsimon.datastructures;

import com.anthonynsimon.datastructures.util.TrieNode;

public class Trie<T> {

    // ASCII offset for lowercase chars
    protected static final int CHAR_OFFSET = 97;

    protected static final int ALPHABET_COUNT = 26;

    protected TrieNode<T> root;

    public Trie() {
        this.root = new TrieNode<>(ALPHABET_COUNT);
    }

    public void put(String word, T value) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T get(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Map the ASCII char index to the range of the 26 english letters
    protected int charIndexAt(String word, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeWorker(String word, TrieNode<T> node, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TrieNode<T> getNodeAtLast(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
