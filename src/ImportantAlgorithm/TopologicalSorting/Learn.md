## Topological Sorting (Topo Sort)

Topological sorting is one of the most important graph algorithms for solving dependency-based problems.

1. What is Topological Sorting?
<br>
Topological sorting is a linear ordering of vertices of a Directed Acyclic Graph (DAG) such that for every directed edge u → v, vertex u appears before vertex v.

There are two necessary conditions:
- The graph must be directed.
- The graph must not contain a cycle.

Indegree and Outdegree
- ***Indegree:*** Number of incoming edges to a vertex.
- ***Outdegree:*** Number of outgoing edges from a vertex.

## Intuition

Ask yourself:

Which node can I process without completing any other node?

The answer is any node having indegree == 0.

Once you process that node, remove its outgoing edges by decreasing the indegree of its neighbours.

If any neighbour's indegree becomes zero, it is now ready to be processed.

## Algorithm
1. Calculate the indegree of every vertex.
2. Insert all vertices having indegree 0 into a queue.
3. Remove a vertex from the queue.
4. Add it to the answer.
5. Decrease the indegree of all its outgoing neighbours by 1.
6. If any neighbour's indegree becomes 0, add it to the queue.
7. Repeat until the queue becomes empty.
