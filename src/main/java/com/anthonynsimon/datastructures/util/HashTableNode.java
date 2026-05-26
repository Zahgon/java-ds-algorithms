package com.anthonynsimon.datastructures.util;

public class HashTableNode<K, V> {

    private K key;

    private V value;

    private HashTableNode<K, V> next;

    public HashTableNode(K key, V value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }

    public K getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashTableNode<K, V> getNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNext(HashTableNode<K, V> node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
