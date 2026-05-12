package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearch<V> extends Search<V> {

    public BreadthFirstSearch(WeightedGraph<V> graph,
                              Vertex<V> source) {

        super(graph);
        search(source);
    }

    @Override
    public void search(Vertex<V> source) {

        Queue<Vertex<V>> queue = new LinkedList<>();

        marked.add(source);
        edgeTo.put(source, null);

        queue.offer(source);

        while (!queue.isEmpty()) {

            Vertex<V> current = queue.poll();

            for (Vertex<V> neighbor :
                    current.getAdjacentVertices().keySet()) {

                if (!marked.contains(neighbor)) {

                    marked.add(neighbor);

                    edgeTo.put(neighbor, current);

                    queue.offer(neighbor);
                }
            }
        }
    }
}