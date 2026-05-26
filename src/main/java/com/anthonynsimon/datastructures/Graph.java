package com.anthonynsimon.datastructures;

import com.anthonynsimon.datastructures.util.GraphNode;
import java.util.ArrayList;

// Undirected Graph
public class Graph {

    // Keep track of all vertices as some of them might not have edges
    protected ArrayList<GraphNode> vertices;

    public Graph() {
        this.vertices = new ArrayList<>();
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsVertex(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Adds a new vertex without any edges as long as it doesn't exist already
    public void addVertex(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVertex(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Creates an edge between a pair of vertices
    // No new object instantiated, simple created as a reference to each other
    public void addEdge(String idFrom, String idTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Removes an edge if it exists
    public void removeEdge(String idFrom, String idTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns the number of edges between the vertices with given id's
    // Result of 0 means there is no path between them.
    public int distanceBetween(String idFrom, String idTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Returns true if there is a path that connects the pair of vertices
    public boolean pathExists(String idFrom, String idTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected GraphNode getVertex(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
