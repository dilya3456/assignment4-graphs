import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Graph {
    private final Map<Integer, Vertex> vertices = new LinkedHashMap<>();
    private final Map<Integer, List<Integer>> adjacencyList = new LinkedHashMap<>();
    private final Map<Integer, List<Edge>> weightedAdjacencyList = new LinkedHashMap<>();
    private final List<Edge> edges = new ArrayList<>();
    private final boolean directed;

    public Graph(boolean directed) {
        this.directed = directed;
    }

    public void addVertex(Vertex v) {
        if (!vertices.containsKey(v.getId())) {
            vertices.put(v.getId(), v);
            adjacencyList.put(v.getId(), new ArrayList<>());
            weightedAdjacencyList.put(v.getId(), new ArrayList<>());
        }
    }

    public void addEdge(int from, int to) {
        addEdge(from, to, 1);
    }

    public void addEdge(int from, int to, int weight) {
        if (!vertices.containsKey(from) || !vertices.containsKey(to)) {
            throw new IllegalArgumentException("Both vertices must exist before adding an edge.");
        }

        if (from == to) {
            return;
        }

        if (weight < 0) {
            throw new IllegalArgumentException("Weight must be non-negative.");
        }

        if (directed) {
            if (!hasEdge(from, to)) {
                adjacencyList.get(from).add(to);

                Edge edge = new Edge(vertices.get(from), vertices.get(to), weight);
                weightedAdjacencyList.get(from).add(edge);
                edges.add(edge);
            }
        } else {
            if (!hasEdge(from, to) && !hasEdge(to, from)) {
                adjacencyList.get(from).add(to);
                adjacencyList.get(to).add(from);

                Edge forward = new Edge(vertices.get(from), vertices.get(to), weight);
                Edge backward = new Edge(vertices.get(to), vertices.get(from), weight);

                weightedAdjacencyList.get(from).add(forward);
                weightedAdjacencyList.get(to).add(backward);

                edges.add(forward);
            }
        }
    }

    private boolean hasEdge(int from, int to) {
        return adjacencyList.containsKey(from) && adjacencyList.get(from).contains(to);
    }

    public void printGraph() {
        System.out.println("Graph representation (Adjacency List):");
        for (Map.Entry<Integer, List<Integer>> entry : adjacencyList.entrySet()) {
            System.out.println("V" + entry.getKey() + " -> " + entry.getValue());
        }
    }

    public void printWeightedGraph() {
        System.out.println("Weighted graph representation:");
        for (Map.Entry<Integer, List<Edge>> entry : weightedAdjacencyList.entrySet()) {
            List<String> connections = new ArrayList<>();
            for (Edge edge : entry.getValue()) {
                connections.add(edge.getDestination().getId() + "(w=" + edge.getWeight() + ")");
            }
            System.out.println("V" + entry.getKey() + " -> " + connections);
        }
    }

    public void bfs(int start) {
        List<Integer> order = bfsTraversal(start);
        System.out.println("BFS traversal from vertex " + start + ": " + order);
    }

    public void dfs(int start) {
        List<Integer> order = dfsTraversal(start);
        System.out.println("DFS traversal from vertex " + start + ": " + order);
    }

    public List<Integer> bfsTraversal(int start) {
        validateStartVertex(start);

        List<Integer> order = new ArrayList<>();
        Set<Integer> visited = new LinkedHashSet<>();
        Queue<Integer> queue = new ArrayDeque<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            order.add(current);

            for (int neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        return order;
    }

    public List<Integer> dfsTraversal(int start) {
        validateStartVertex(start);

        List<Integer> order = new ArrayList<>();
        Set<Integer> visited = new LinkedHashSet<>();

        dfsRecursive(start, visited, order);
        return order;
    }

    private void dfsRecursive(int current, Set<Integer> visited, List<Integer> order) {
        visited.add(current);
        order.add(current);

        for (int neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited, order);
            }
        }
    }

    public void dijkstra(int start) {
        validateStartVertex(start);

        int n = vertices.size();
        int[] distances = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(distances, Integer.MAX_VALUE);
        distances[start] = 0;

        for (int count = 0; count < n; count++) {
            int current = getMinDistanceVertex(distances, visited);
            if (current == -1) {
                break;
            }

            visited[current] = true;

            for (Edge edge : weightedAdjacencyList.get(current)) {
                int neighbor = edge.getDestination().getId();
                int weight = edge.getWeight();

                if (!visited[neighbor]
                        && distances[current] != Integer.MAX_VALUE
                        && distances[current] + weight < distances[neighbor]) {
                    distances[neighbor] = distances[current] + weight;
                }
            }
        }

        System.out.println("Dijkstra shortest paths from vertex " + start + ":");
        for (int i = 0; i < n; i++) {
            if (distances[i] == Integer.MAX_VALUE) {
                System.out.println("V" + i + " -> unreachable");
            } else {
                System.out.println("V" + i + " -> " + distances[i]);
            }
        }
    }

    private int getMinDistanceVertex(int[] distances, boolean[] visited) {
        int minDistance = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < distances.length; i++) {
            if (!visited[i] && distances[i] < minDistance) {
                minDistance = distances[i];
                minIndex = i;
            }
        }

        return minIndex;
    }

    private void validateStartVertex(int start) {
        if (!vertices.containsKey(start)) {
            throw new IllegalArgumentException("Start vertex does not exist: " + start);
        }
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getEdgeCount() {
        return edges.size();
    }

    public boolean hasVertex(int id) {
        return vertices.containsKey(id);
    }

    public boolean isDirected() {
        return directed;
    }
}