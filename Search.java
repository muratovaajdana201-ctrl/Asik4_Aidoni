package org.example;

import java.util.*;

public abstract class Search<V> {

    protected WeightedGraph<V> graph;
    protected Set<Vertex<V>> marked;
    protected Map<Vertex<V>, Vertex<V>> edgeTo;

    public Search(WeightedGraph<V> graph) {
        this.graph = graph;
        this.marked = new HashSet<>();
        this.edgeTo = new HashMap<>();
    }

    public abstract void search(Vertex<V> source);

    public boolean hasPathTo(Vertex<V> destination) {
        return marked.contains(destination);
    }

    public List<Vertex<V>> pathTo(Vertex<V> destination) {

        if (!hasPathTo(destination)) {
            return null;
        }

        LinkedList<Vertex<V>> path = new LinkedList<>();

        Vertex<V> current = destination;

        while (current != null) {
            path.addFirst(current);
            current = edgeTo.get(current);
        }

        return path;
    }
}