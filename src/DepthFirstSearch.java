public class DepthFirstSearch {

    private boolean[] marked;  // marked[v] = has vertex v been visited?
    private int[] edgeTo;      // edgeTo[v] = previous vertex on path from source to v
    private int source;        // source vertex

    public DepthFirstSearch(Graph g, int source) {
        this.source = source;
        marked = new boolean[g.getVertices()];
        edgeTo = new int[g.getVertices()];

        System.out.println("=== Depth First Search (DFS) Trace ===");
        System.out.println("Source vertex: " + vertexName(source));
        System.out.println();

        dfs(g, source);
    }

    // Recursive DFS from vertex v
    private void dfs(Graph g, int v) {
        marked[v] = true;
        System.out.println("Visiting: " + vertexName(v));

        for (int w : g.getAdjList(v)) {
            if (!marked[w]) {
                System.out.println("  -> Checking neighbor " + vertexName(w)
                        + " (not visited) -> moving to " + vertexName(w));
                edgeTo[w] = v;
                dfs(g, w);
            } else {
                System.out.println("  -> Checking neighbor " + vertexName(w)
                        + " (already visited) -> skip");
            }
        }
        System.out.println("Backtracking from: " + vertexName(v));
    }

    // Check if vertex v is reachable from source
    public boolean hasPathTo(int v) {
        return marked[v];
    }

    // Helper: convert vertex index to letter (0=A, 1=B, ...)
    public static String vertexName(int v) {
        return String.valueOf((char) ('A' + v));
    }
}