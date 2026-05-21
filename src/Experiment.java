import java.util.ArrayList;
import java.util.List;

public class Experiment {
    private static class Result {
        int size;
        long bfsTime;
        long dfsTime;
        List<Integer> bfsOrder;
        List<Integer> dfsOrder;

        Result(int size, long bfsTime, long dfsTime, List<Integer> bfsOrder, List<Integer> dfsOrder) {
            this.size = size;
            this.bfsTime = bfsTime;
            this.dfsTime = dfsTime;
            this.bfsOrder = bfsOrder;
            this.dfsOrder = dfsOrder;
        }
    }

    private final List<Result> results = new ArrayList<>();

    public void runTraversals(Graph g) {
        int startVertex = 0;

        long bfsStart = System.nanoTime();
        List<Integer> bfsOrder = g.bfsTraversal(startVertex);
        long bfsEnd = System.nanoTime();

        long dfsStart = System.nanoTime();
        List<Integer> dfsOrder = g.dfsTraversal(startVertex);
        long dfsEnd = System.nanoTime();

        Result result = new Result(
                g.getVertexCount(),
                bfsEnd - bfsStart,
                dfsEnd - dfsStart,
                bfsOrder,
                dfsOrder
        );

        results.add(result);

        System.out.println("======================================");
        System.out.println("GRAPH SIZE: " + g.getVertexCount());

        if (g.getVertexCount() == 10) {
            g.printGraph();
        }

        System.out.println("BFS traversal from vertex 0: " + bfsOrder);
        System.out.println("DFS traversal from vertex 0: " + dfsOrder);
        System.out.println("BFS time: " + result.bfsTime + " ns");
        System.out.println("DFS time: " + result.dfsTime + " ns");
        System.out.println();
    }

    public void runMultipleTests() {
        int[] sizes = {10, 30, 100};

        for (int size : sizes) {
            Graph graph = createGraph(size);
            runTraversals(graph);
        }
    }

    public void printResults() {
        System.out.println("=== PERFORMANCE RESULTS ===");
        System.out.printf("%-12s %-15s %-15s%n", "Vertices", "BFS Time (ns)", "DFS Time (ns)");

        for (Result result : results) {
            System.out.printf("%-12d %-15d %-15d%n",
                    result.size,
                    result.bfsTime,
                    result.dfsTime);
        }
    }

    private Graph createGraph(int size) {
        Graph graph = new Graph(false);

        for (int i = 0; i < size; i++) {
            graph.addVertex(new Vertex(i));
        }

        if (size == 10) {
            graph.addEdge(0, 1);
            graph.addEdge(0, 2);
            graph.addEdge(0, 3);

            graph.addEdge(1, 4);
            graph.addEdge(1, 5);

            graph.addEdge(2, 6);

            graph.addEdge(3, 7);
            graph.addEdge(3, 8);

            graph.addEdge(6, 9);
        } else {
            for (int i = 0; i < size; i++) {
                int leftChild = 2 * i + 1;
                int rightChild = 2 * i + 2;

                if (leftChild < size) {
                    graph.addEdge(i, leftChild);
                }
                if (rightChild < size) {
                    graph.addEdge(i, rightChild);
                }
            }
        }

        return graph;
    }
    public void runBonusDijkstraDemo() {
        Graph weightedGraph = createWeightedGraph();

        System.out.println("======================================");
        System.out.println("BONUS TASK: DIJKSTRA'S ALGORITHM");
        weightedGraph.printWeightedGraph();
        weightedGraph.dijkstra(0);
        System.out.println();
    }

    private Graph createWeightedGraph() {
        Graph graph = new Graph(false);

        for (int i = 0; i < 6; i++) {
            graph.addVertex(new Vertex(i));
        }

        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 2);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 5);
        graph.addEdge(2, 3, 8);
        graph.addEdge(2, 4, 10);
        graph.addEdge(3, 4, 2);
        graph.addEdge(3, 5, 6);
        graph.addEdge(4, 5, 3);

        return graph;
    }
}