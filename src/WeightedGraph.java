import java.util.*;

public class WeightedGraph<V> {

    private final boolean undirected;
    private final Map<Vertex<V>, List<Vertex<V>>> map = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(Vertex<V> v) {
        if (hasVertex(v)) {
            return;
        }

        map.put(v, new LinkedList<>());
    }

    public void addEdge(Vertex<V> source, Vertex<V> dest, double weight) {
        if (!hasVertex(source)) {
            addVertex(source);
        }

        if (!hasVertex(dest)) {
            addVertex(dest);
        }

        if (hasEdge(source, dest) || source.equals(dest)) {
            return;
        }

        source.addAdjacentVertex(dest, weight);
        map.get(source).add(dest);

        if (undirected) {
            dest.addAdjacentVertex(source, weight);
            map.get(dest).add(source);
        }
    }

    public boolean hasVertex(Vertex<V> v) {
        return map.containsKey(v);
    }

    public boolean hasEdge(Vertex<V> source, Vertex<V> dest) {
        if (!hasVertex(source)) return false;

        return map.get(source).contains(dest);
    }

    public List<Vertex<V>> adjacencyList(Vertex<V> v) {
        if (!hasVertex(v)) return null;

        return map.get(v);
    }

    public double getWeight(Vertex<V> source, Vertex<V> dest) {
        return source.getAdjacentVertices().get(dest);
    }
}