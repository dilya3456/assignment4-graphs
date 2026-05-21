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

## Bonus Task: Dijkstra’s Algorithm

For the bonus task, I implemented **Dijkstra’s Algorithm** to find the shortest path from a starting vertex to all other vertices in a **weighted graph**.

### Purpose
The goal of this bonus task was to extend the original graph project so that the graph could store **edge weights** and support **shortest path calculation** from one selected starting vertex.

### What I changed
To implement this task, I made the following changes:
- extended the `Edge` class by adding a `weight` field
- updated the graph structure to support **weighted edges**
- added an overloaded method `addEdge(int from, int to, int weight)`
- implemented the method `dijkstra(int start)` in the `Graph` class
- added a bonus demonstration in the `Experiment` class

### How the algorithm works
Dijkstra’s Algorithm starts from one selected vertex and calculates the shortest distance from that vertex to all other vertices in the graph.

The algorithm works as follows:
1. The start vertex gets distance `0`
2. All other vertices are initialized with a very large value, which represents infinity
3. The algorithm repeatedly selects the **unvisited vertex with the smallest current distance**
4. Then it checks all connected weighted edges and updates distances if a shorter path is found
5. This process continues until all reachable vertices are processed

In my implementation, I used:
- an array for distances
- an array for visited vertices
- simple loops

I did **not** use a priority queue, because the task explicitly allowed a simpler implementation. 

### Why weighted edges are needed
BFS and DFS only traverse the graph, but they do not calculate the shortest weighted path.  
Dijkstra’s Algorithm requires **weights on edges**, because it compares path costs and always chooses the currently cheapest path.

### Program Output
The bonus part of the program prints:
- the **weighted graph representation**
- the **shortest distance from the starting vertex to every other vertex**

This makes it easy to verify that the algorithm works correctly.

### Example of output meaning
If the program prints:

- `V0 -> 0`
- `V1 -> 3`
- `V2 -> 2`

this means:
- the distance from the start vertex to `V0` is `0`
- the shortest distance to `V1` is `3`
- the shortest distance to `V2` is `2`
## Bonus Screenshots

### Weighted graph output
![Weighted graph output](docs/screenshots/bonus-weighted-graph.png)

### Dijkstra output
![Dijkstra output](docs/screenshots/bonus-dijkstra-output.png)
### Conclusion
This bonus task extended the original graph traversal system into a **weighted graph system**.  
While BFS and DFS are used for traversal, **Dijkstra’s Algorithm** is used for shortest path calculation. This addition made the project more complete and showed the difference between simple traversal algorithms and path-finding algorithms.