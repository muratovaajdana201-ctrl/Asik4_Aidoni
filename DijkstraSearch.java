package org.example;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> extends Search<V> {

    private Map<Vertex<V>, Double> distTo;

    public DijkstraSearch(WeightedGraph<V> graph,
                          Vertex<V> source) {

        super(graph);

        distTo = new HashMap<>();

        search(source);
    }

    @Override
    public void search(Vertex<V> source) {

        PriorityQueue<Vertex<V>> pq =
                new PriorityQueue<>(
                        Comparator.comparingDouble(
                                v -> distTo.getOrDefault(
                                        v,
                                        Double.POSITIVE_INFINITY
                                )
                        )
                );

        for (Vertex<V> vertex : graph.getVertices()) {
            distTo.put(vertex, Double.POSITIVE_INFINITY);
        }

        distTo.put(source, 0.0);

        edgeTo.put(source, null);

        pq.offer(source);

        while (!pq.isEmpty()) {

            Vertex<V> current = pq.poll();

            if (marked.contains(current)) {
                continue;
            }

            marked.add(current);

            for (Map.Entry<Vertex<V>, Double> entry :
                    current.getAdjacentVertices().entrySet()) {

                Vertex<V> neighbor = entry.getKey();

                double weight = entry.getValue();

                double newDistance =
                        distTo.get(current) + weight;

                if (newDistance < distTo.get(neighbor)) {

                    distTo.put(neighbor, newDistance);

                    edgeTo.put(neighbor, current);

                    pq.offer(neighbor);
                }
            }
        }
    }

    public double getDistanceTo(Vertex<V> destination) {

        return distTo.getOrDefault(
                destination,
                Double.POSITIVE_INFINITY
        );
    }
}