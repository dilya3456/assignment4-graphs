# Assignment 4: Graph Traversal and Representation System

## Overview
This project implements graph representation and traversal in Java using an **adjacency list**.

Implemented algorithms:
- **Breadth-First Search (BFS)**
- **Depth-First Search (DFS)**

The program was tested on graphs with **10, 30, and 100 vertices**.

## Class Descriptions

### Vertex
Represents one vertex in the graph.  
Contains the field `id`, constructor, getter, and `toString()`.

### Edge
Represents one edge between two vertices.  
Contains `source`, `destination`, constructor, getters, and `toString()`.

### Graph
Represents the graph using an adjacency list.  
Contains methods to add vertices, add edges, print the graph, and run BFS and DFS.

### Experiment
Runs BFS and DFS on graphs of different sizes and measures execution time using `System.nanoTime()`.

## Algorithm Descriptions

### BFS
BFS visits vertices **level by level**.

Use cases:
- shortest path in an unweighted graph
- level-order traversal

Time complexity: **O(V + E)**

### DFS
DFS goes **as deep as possible** before backtracking.

Use cases:
- path exploration
- cycle detection

Time complexity: **O(V + E)**

## Experimental Results

### Small Graph Output
Adjacency list for the graph with 10 vertices:

```text id="i2p1zq"
V0 -> [1, 2, 3]
V1 -> [0, 4, 5]
V2 -> [0, 6]
V3 -> [0, 7, 8]
V4 -> [1]
V5 -> [1]
V6 -> [2, 9]
V7 -> [3]
V8 -> [3]
V9 -> [6]

```
Traversal order from vertex `0`:
- **BFS:** `[0, 1, 2, 3, 4, 5, 6, 7, 8, 9]`
- **DFS:** `[0, 1, 4, 5, 2, 6, 9, 3, 7, 8]`

## Execution Time

| Vertices | BFS Time (ns) | DFS Time (ns) |
|----------|---------------|---------------|
| 10       | 59291         | 20875         |
| 30       | 28125         | 28000         |
| 100      | 86625         | 79500         |

## Analysis

### How does graph size affect BFS and DFS performance?
As graph size increases, execution time also increases.

### Which traversal is faster in your experiments?
For 10 vertices, DFS was faster.  
For 30 vertices, BFS and DFS were almost the same.  
For 100 vertices, DFS was slightly faster.

### Do results match the expected complexity O(V + E)?
Yes, the results generally match the expected complexity.

### How does graph structure affect traversal order?
Traversal order depends on how vertices are connected and on the order of neighbors in the adjacency list.

### When is BFS preferred over DFS?
BFS is preferred when the shortest path in an unweighted graph is needed.

### What are the limitations of DFS?
DFS does not guarantee the shortest path and may go deeply into one branch before exploring others.

## Screenshots

### Graph structure
![Graph structure](docs/screenshots/graph-output.png)

### BFS output
![BFS output](docs/screenshots/bfs-output.png)

### DFS output
![DFS output](docs/screenshots/dfs-output.png)

### Performance results
![Performance results](docs/screenshots/performance-output.png)

## Reflection

This assignment helped me understand graph representation using an adjacency list and the difference between BFS and DFS. BFS explores the graph level by level, while DFS goes deeper before backtracking.

I also learned that graph structure affects traversal order and that both algorithms generally follow the expected complexity O(V + E). The main challenge was implementing the graph structure correctly and making the output clear.
