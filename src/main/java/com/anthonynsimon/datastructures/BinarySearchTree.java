package com.anthonynsimon.datastructures;

import com.anthonynsimon.datastructures.util.BinaryNode;

public class BinarySearchTree<T extends Comparable<T>> {

    protected BinaryNode<T> root;

    protected int size;

    public BinarySearchTree() {
        this.size = 0;
    }

    // Helper function for some algorithms that operate on the tree
    public BinaryNode<T> getRootNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Inserts data while keeping the BST property
    public void insert(T data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns given data if node with matching data was found in tree
    public T find(T data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Removes node with matching data if found
    public void remove(T data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns the number of nodes in tree
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Deletes all nodes in tree
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns true if tree has no nodes
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns the contents of tree as string
    // In-order traversal with default glue string between elements
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns the contents of tree as string with separator (glue) string
    public String toString(String separator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Recursive function for finding the right spot and inserting a new node
    private void insertWorker(T data, BinaryNode<T> node) {
        // If node is null, we are at root, create new root
        if (node == null) {
            this.root = new BinaryNode<T>(data, null);
            this.size++;
        } else // If new data is larger than the current node's data, then it belongs to the right side
        if (node.getData().compareTo(data) < 0) {
            // If node already has a right child, call insert function on it
            if (node.hasRightChild()) {
                insertWorker(data, node.getRight());
            } else // If node has no right child, then setup new node with new data as right child
            {
                node.setRight(new BinaryNode<T>(data, node));
                this.size++;
            }
        } else // If new data is smaller than the current node's data, then it belongs to the left side
        // Repeat same steps as if it was the right side but inversed
        {
            if (node.hasLeftChild()) {
                insertWorker(data, node.getLeft());
            } else {
                node.setLeft(new BinaryNode<T>(data, node));
                this.size++;
            }
        }
    }

    // Recursively search for node with given data using Binary Search
    private BinaryNode<T> findWorker(T data, BinaryNode<T> node) {
        if (node == null) {
            return null;
        }
        if (node.getData() == data) {
            return node;
        } else if (node.getData().compareTo(data) < 0) {
            return findWorker(data, node.getRight());
        } else {
            return findWorker(data, node.getLeft());
        }
    }

    // Recursively search for node to remove and decide on how to remove it based on specific case
    private void removeWorker(T data, BinaryNode<T> root) {
        // Do binary search recursively until node to delete is found
        BinaryNode<T> node = findWorker(data, root);
        // Return if no matching node was found
        if (node == null) {
            return;
        }
        // If node has any children, then decide on what specific case are we dealing with
        if (node.hasAnyChildren()) {
            // If node has both children, look for max child on the left side and replace
            // node to delete with it
            if (node.hasBothChildren()) {
                BinaryNode<T> maxChildLeft = findMaxChild(node.getLeft());
                removeWorker(maxChildLeft.getData(), node.getLeft());
                node.setData(maxChildLeft.getData());
            } else // If node has only one child...
            {
                // If child is on the left, reconnect parent and child to eliminate current node
                if (node.hasLeftChild()) {
                    if (node.isRoot()) {
                        this.root = node.getLeft();
                    } else if (node.isLeftChild()) {
                        node.getParent().setLeft(node.getLeft());
                    } else {
                        node.getParent().setRight(node.getLeft());
                    }
                } else // If child is on the right, reconnect nodes same as above but inversed
                {
                    if (node.isRoot()) {
                        this.root = node.getRight();
                    } else if (node.isLeftChild()) {
                        node.getParent().setLeft(node.getRight());
                    } else {
                        node.getParent().setRight(node.getRight());
                    }
                }
            }
        } else // If node has no children simply set to null accordingly
        {
            if (node.isRoot()) {
                this.root = null;
            } else if (node.isLeftChild()) {
                node.getParent().setLeft(null);
            } else {
                node.getParent().setRight(null);
            }
        }
        this.size--;
    }

    // Find child with max value of provided node (right-most)
    private BinaryNode<T> findMaxChild(BinaryNode<T> node) {
        if (node == null) {
            return null;
        } else if (node.hasRightChild()) {
            return findMaxChild(node.getRight());
        }
        return node;
    }

    // Traverse in-order and build string out of tree data
    private StringBuilder toStringWorker(BinaryNode<T> node, String separator, StringBuilder stringBuilder) {
        if (node == null) {
            return stringBuilder;
        }
        if (node.getLeft() != null) {
            stringBuilder = toStringWorker(node.getLeft(), separator, stringBuilder);
        }
        stringBuilder.append(node.getData());
        stringBuilder.append(separator);
        if (node.getRight() != null) {
            stringBuilder = toStringWorker(node.getRight(), separator, stringBuilder);
        }
        return stringBuilder;
    }
}
