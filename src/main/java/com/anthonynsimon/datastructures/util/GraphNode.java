package com.anthonynsimon.datastructures.util;

import java.util.ArrayList;

public class GraphNode {

    protected String id;

    protected ArrayList<GraphNode> neighbors;

    public GraphNode(String id) {
        this.id = id;
        this.neighbors = new ArrayList<>();
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNeighbor(GraphNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addNeighbor(GraphNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeNeighbor(GraphNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayList<GraphNode> neighbors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
