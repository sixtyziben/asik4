public class Main {

    public static void main(String[] args) {

        WeightedGraph<String> graph = new WeightedGraph<>();

        Vertex<String> almaty = new Vertex<>("Almaty");
        Vertex<String> astana = new Vertex<>("Astana");
        Vertex<String> shymkent = new Vertex<>("Shymkent");
        Vertex<String> aktobe = new Vertex<>("Aktobe");
        Vertex<String> taraz = new Vertex<>("Taraz");

        graph.addEdge(almaty, astana, 2.1);
        graph.addEdge(almaty, shymkent, 7.8);
        graph.addEdge(astana, aktobe, 5.4);
        graph.addEdge(shymkent, taraz, 1.2);
        graph.addEdge(taraz, aktobe, 3.6);

        System.out.println("BFS:");

        BreadthFirstSearch<String> bfs =
                new BreadthFirstSearch<>(graph, almaty);

        for (Vertex<String> v : bfs.pathTo(aktobe)) {
            System.out.print(v + " ");
        }

        System.out.println();

        System.out.println("\nDijkstra:");

        DijkstraSearch<String> ds =
                new DijkstraSearch<>(graph, almaty);

        for (Vertex<String> v : ds.pathTo(aktobe)) {
            System.out.print(v + " ");
        }

        System.out.println();

        System.out.println("Distance: " + ds.distanceTo(aktobe));
    }
}