import java.util.LinkedList;
import java.util.Queue;

/**
 * Breadth First Search (BFS) Implementation
 * Reference: Sedgewick & Wayne, Algorithms 4th Edition, Page 539
 *
 * BFS explores all neighbors at the current depth before going deeper.
 * Uses a Queue to process vertices level by level.
 */
public class BreadthFirstSearch {

    private boolean[] marked;  // marked[v] = has vertex v been visited?
    private int[] edgeTo;      // edgeTo[v] = previous vertex on shortest path
    private int[] distTo;      // distTo[v] = number of edges on shortest path
    private int source;        // source vertex

    public BreadthFirstSearch(Graph g, int source) {
        this.source = source;
        marked = new boolean[g.getVertices()];
        edgeTo = new int[g.getVertices()];
        distTo = new int[g.getVertices()];

        for (int i = 0; i < g.getVertices(); i++) {
            distTo[i] = Integer.MAX_VALUE; // initialize distances as infinity
        }

        System.out.println("=== Breadth First Search (BFS) Trace ===");
        System.out.println("Source vertex: " + vertexName(source));
        System.out.println();

        bfs(g, source);
    }

    // Iterative BFS using a Queue
    private void bfs(Graph g, int source) {
        Queue<Integer> queue = new LinkedList<>();

        marked[source] = true;
        distTo[source] = 0;
        queue.add(source);

        System.out.println("Enqueue: " + vertexName(source));
        System.out.println();

        while (!queue.isEmpty()) {
            int v = queue.poll();
            System.out.println("Dequeue and visit: " + vertexName(v));

            for (int w : g.getAdjList(v)) {
                if (!marked[w]) {
                    marked[w] = true;
                    edgeTo[w] = v;
                    distTo[w] = distTo[v] + 1;
                    queue.add(w);
                    System.out.println("  -> Neighbor " + vertexName(w)
                            + " not visited -> Enqueue " + vertexName(w)
                            + " (distance from source: " + distTo[w] + ")");
                } else {
                    System.out.println("  -> Neighbor " + vertexName(w)
                            + " already visited -> skip");
                }
            }
            System.out.println();
        }
    }

    // Check if vertex v is reachable from source
    public boolean hasPathTo(int v) {
        return marked[v];
    }

    // Get shortest distance from source to v
    public int distTo(int v) {
        return distTo[v];
    }

    // Helper: convert vertex index to letter (0=A, 1=B, ...)
    public static String vertexName(int v) {
        return String.valueOf((char) ('A' + v));
    }
}
 