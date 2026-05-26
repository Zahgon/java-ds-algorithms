package com.anthonynsimon.datastructures;

import com.anthonynsimon.datastructures.util.HashTableNode;
import java.util.ArrayList;

public class HashTable<K, V> {

    protected final double maxLoadFactor = 0.75d;

    protected final int capacityGrowth = 2;

    protected final int initialCapacity;

    protected int size;

    protected int currentCapacity;

    protected ArrayList<HashTableNode<K, V>> buckets;

    public HashTable() {
        this(16);
    }

    // Initialize with desired initial number of buckets
    public HashTable(int initialCapacity) {
        this.initialCapacity = nearestPowerOfTwo(initialCapacity);
        resetHashTable();
    }

    protected static int nearestPowerOfTwo(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void resetHashTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns the value stored under the given key, if found
    public V get(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void ensureCapacity(int intendedCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Inserts a Key, Value pair into the table
    public void put(K key, V value) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Removes the Key, Value pair based on the provided Key
    public void remove(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns array of all values in table
    // Traverse each bucket and add value to results
    public V[] values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns array of all keys in table
    // Traverse each bucket and add key to results
    public K[] keys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns if some node in table contains provided key
    public boolean containsKey(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns if some node in table contains provided value
    public boolean containsValue(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns the total number of Key, Value pairs in the table
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Empty out the table
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Hash the key and find the appropriate bucket index
    protected int getBucketIndex(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int hash(int h) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns the node with the matching key, if any
    // Searches only inside the appropriate bucket
    private HashTableNode<K, V> getNodeWithKey(K key) {
        if (size() == 0 || key == null) {
            return null;
        }
        int bucketIndex = getBucketIndex(key);
        HashTableNode<K, V> current = buckets.get(bucketIndex);
        while (current != null) {
            if (current.getKey().equals(key)) {
                return current;
            }
            current = current.getNext();
        }
        return null;
    }

    // Returns the node with the matching value, if any
    // Must search the entire table since the value doesn't give us
    // a clue about a possible bucket
    private HashTableNode<K, V> getNodeWithValue(V value) {
        if (size() == 0) {
            return null;
        }
        for (int i = 0; i < buckets.size(); i++) {
            HashTableNode<K, V> current = buckets.get(i);
            while (current != null) {
                if (current.getValue().equals(value)) {
                    return current;
                }
                current = current.getNext();
            }
        }
        return null;
    }
}
