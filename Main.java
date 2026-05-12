package org.example;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        WeightedGraph<String> graph =
                new WeightedGraph<>(true);

        Vertex<String> newYork =
                new Vertex<>("New York");

        Vertex<String> chicago =
                new Vertex<>("Chicago");

        Vertex<String> losAngeles =
                new Vertex<>("Los Angeles");

        Vertex<String> miami =
                new Vertex<>("Miami");

        Vertex<String> houston =
                new Vertex<>("Houston");

        Vertex<String> sanFrancisco =
                new Vertex<>("San Francisco");

        Vertex<String> seattle =
                new Vertex<>("Seattle");

        Vertex<String> washington =
                new Vertex<>("Wasington");

        graph.addEdge(newYork, chicago, 800);
        graph.addEdge(chicago, houston, 1080);
        graph.addEdge(houston, miami, 1180);
        graph.addEdge(newYork, losAngeles, 2800);
        graph.addEdge(losAngeles, sanFrancisco, 615);
        graph.addEdge(seattle, chicago, 2800);
        graph.addEdge(washington, newYork, 360);
        graph.addEdge(washington, miami, 1700);
        graph.addEdge(chicago, losAngeles, 1800);

        System.out.println(
                "=== BFS: New York -> Seattle ==="
        );

        BreadthFirstSearch<String> bfs =
                new BreadthFirstSearch<>(
                        graph,
                        newYork
                );

        List<Vertex<String>> bfsPath =
                bfs.pathTo(seattle);

        if (bfsPath != null) {

            for (Vertex<String> v : bfsPath) {
                System.out.print(v + " ");
            }

            System.out.println();
        }

        System.out.println(
                "\n=== Dijkstra: New York -> Seattle ==="
        );

        DijkstraSearch<String> dijkstra =
                new DijkstraSearch<>(
                        graph,
                        newYork
                );

        List<Vertex<String>> dijkstraPath =
                dijkstra.pathTo(seattle);

        if (dijkstraPath != null) {

            for (Vertex<String> v : dijkstraPath) {
                System.out.print(v + " ");
            }

            System.out.println();
        }

        System.out.println(
                "Distance: "
                        + dijkstra.getDistanceTo(seattle)
        );
    }
}