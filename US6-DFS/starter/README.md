# Depth-first discovery order

Read a directed graph from standard input. The first three integers are the vertex count N (1 to 10,000), edge count M (0 to 30,000), and zero-based start. Each of the next M pairs gives a directed edge from one vertex to another. Preserve edge input order within each vertex. Parallel edges, self loops and disconnected vertices are valid. Print the reachable vertices in depth-first preorder separated by spaces. Examine each vertex's outgoing edges in their input order.

Complete discoveryOrder in Main.java.

Trace the active call stack with one iterator per vertex. Continue a parent's next edge only after finishing the current branch. Mark each vertex as soon as it is discovered. The work takes O(N + M) time and O(N + M) space including the input graph.

Trace the sample before running it. Then try a single vertex, a disconnected vertex, repeated edges, and edges that form a cycle.

Use JDK 17 or later. Compile with javac --release 17 Main.java. Run java Main < sample.in and compare the result with sample.expected. An unfinished learner attempt exits 2 and writes a diagnostic to standard error.
