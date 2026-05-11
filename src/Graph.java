import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Graph {
    private final Map<Integer, Vertex> vertices = new LinkedHashMap<>();
    private final Map<Integer, List<Integer>> adjacencyList = new LinkedHashMap<>();
    private final List<Edge> edges = new ArrayList<>();
    private final boolean directed;

    public Graph(boolean directed) {
        this.directed = directed;
    }

    public void addVertex(Vertex v) {
        if (!vertices.containsKey(v.getId())) {
            vertices.put(v.getId(), v);
            adjacencyList.put(v.getId(), new ArrayList<>());
        }
    }

    public void addEdge(int from, int to) {
        if (!vertices.containsKey(from) || !vertices.containsKey(to)) {
            throw new IllegalArgumentException("Both vertices must exist before adding an edge.");
        }

        if (from == to) {
            return; // reject self-loop
        }

        if (directed) {
            if (!hasEdge(from, to)) {
                adjacencyList.get(from).add(to);
                edges.add(new Edge(vertices.get(from), vertices.get(to)));
            }
        } else {
            if (!hasEdge(from, to) && !hasEdge(to, from)) {
                adjacencyList.get(from).add(to);
                adjacencyList.get(to).add(from);
                edges.add(new Edge(vertices.get(from), vertices.get(to)));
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