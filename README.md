# Assignment 4: Graph Traversal and Representation System

## Project Overview
This project implements graph representation and graph traversal in Java using an adjacency list.

The project includes the following classes:
- **Vertex** — represents a graph node
- **Edge** — represents a connection between two vertices
- **Graph** — stores the graph structure and traversal methods
- **Experiment** — runs tests and measures execution time
- **Main** — starts the program

The implemented traversal algorithms are:
- **Breadth-First Search (BFS)**
- **Depth-First Search (DFS)**

The program was tested on graphs with **10, 30, and 100 vertices**.

## Graph Structure
A graph is a non-linear data structure made of:
- **vertices** — nodes
- **edges** — connections between nodes

In this project, the graph is stored using an **adjacency list**, where each vertex keeps a list of its neighboring vertices.

Example:
V0 -> [1, 2, 3]
V1 -> [0, 4, 5]
V2 -> [0, 6]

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
Breadth-First Search (BFS) visits vertices **level by level**.

**Steps:**
1. Start from the selected vertex
2. Mark it as visited
3. Add it to a queue
4. Visit all unvisited neighbors
5. Continue until the queue becomes empty

**Use cases:**
- shortest path in an unweighted graph
- level-order traversal
- connectivity checking

**Time complexity:** `O(V + E)`

### DFS
Depth-First Search (DFS) goes **as deep as possible** before backtracking.

**Steps:**
1. Start from the selected vertex
2. Mark it as visited
3. Move deeper to one unvisited neighbor
4. Continue until there are no unvisited neighbors
5. Backtrack and continue

**Use cases:**
- path exploration
- cycle detection
- connected component analysis

**Time complexity:** `O(V + E)`

## Experimental Results

### Small Graph Output
Adjacency list for the graph with 10 vertices:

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

Traversal order from vertex `0`:
- **BFS:** `[0, 1, 2, 3, 4, 5, 6, 7, 8, 9]`
- **DFS:** `[0, 1, 4, 5, 2, 6, 9, 3, 7, 8]`

### Execution Time

| Vertices | BFS Time (ns) | DFS Time (ns) |
|----------|---------------|---------------|
| 10       | 47042         | 11917         |
| 30       | 37750         | 28709         |
| 100      | 67625         | 41416         |

## Analysis

### How does graph size affect BFS and DFS performance?
As graph size increases, execution time generally increases. Larger graphs contain more vertices and edges, so traversal takes more time.

### Which traversal is faster in your experiments?
For 10 vertices, DFS was faster.  
For 30 vertices, DFS was faster.  
For 100 vertices, DFS was faster.

### Do results match the expected complexity O(V + E)?
Yes, the results generally match the expected complexity. Both BFS and DFS scale with the number of vertices and edges.

### How does graph structure affect traversal order?
Traversal order depends on how vertices are connected and on the order of neighbors in the adjacency list. In this project, BFS and DFS visited the same vertices but in different orders because the graph has branches.

### When is BFS preferred over DFS?
BFS is preferred when the shortest path in an unweighted graph is needed or when level-by-level traversal is required.

### What are the limitations of DFS?
DFS does not guarantee the shortest path. It may also go deeply into one branch before exploring other branches.

## Screenshots

### Small graph output
![Small graph output](docs/screenshots/small-graph-output.png)

### Medium graph output
![Medium graph output](docs/screenshots/medium-graph-output.png)

### Large graph output
![Large graph output](docs/screenshots/large-graph-output.png)

### Performance results
![Performance results](docs/screenshots/performance-results.png)

## Reflection
This assignment helped me understand graph representation using an adjacency list and the difference between BFS and DFS. BFS explores the graph level by level, while DFS goes deeper before backtracking.

I also learned that graph structure affects traversal order and that both algorithms generally follow the expected complexity `O(V + E)`. The main challenge was implementing the graph structure correctly and making the output clear and readable.