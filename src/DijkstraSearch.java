import java.util.*;

public class DijkstraSearch<V> extends Search<V> {

    private Map<Vertex<V>, Double> distTo;

    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> source) {
        super(source);

        distTo = new HashMap<>();

        dijkstra(graph, source);
    }

    private void dijkstra(WeightedGraph<V> graph, Vertex<V> source) {

        PriorityQueue<Vertex<V>> pq =
                new PriorityQueue<>(Comparator.comparingDouble(distTo::get));

        for (Vertex<V> v : graph.adjacencyList(source)) {
            distTo.put(v, Double.POSITIVE_INFINITY);
        }

        distTo.put(source, 0.0);

        pq.add(source);

        while (!pq.isEmpty()) {

            Vertex<V> current = pq.poll();

            marked.add(current);

            List<Vertex<V>> neighbors = graph.adjacencyList(current);

            if (neighbors == null) continue;

            for (Vertex<V> neighbor : neighbors) {

                double newDistance =
                        distTo.get(current) + graph.getWeight(current, neighbor);

                if (!distTo.containsKey(neighbor)
                        || newDistance < distTo.get(neighbor)) {

                    distTo.put(neighbor, newDistance);

                    edgeTo.put(neighbor, current);

                    pq.add(neighbor);
                }
            }
        }
    }

    public double distanceTo(Vertex<V> v) {
        return distTo.getOrDefault(v, Double.POSITIVE_INFINITY);
    }
}