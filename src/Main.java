
public class Main {

    public static void main(String[] args) {

        // --------------------------------------------------------
        // TASK 1 & 3 – Depth First Search
        // --------------------------------------------------------
        System.out.println("============================================================");
        System.out.println("  TASK 1 & 3 – Depth First Search (DFS)");
        System.out.println("============================================================");

        Graph g = buildGraph();

        // Source vertex A = 0
        DepthFirstSearch dfs = new DepthFirstSearch(g, 0);

        System.out.println();
        System.out.print("DFS Visit Order (from A): ");
        printVisitOrder(g, 0, "DFS");

        System.out.println();
        System.out.println("============================================================");

        // --------------------------------------------------------
        // TASK 2 & 3 – Breadth First Search
        // --------------------------------------------------------
        System.out.println("  TASK 2 & 3 – Breadth First Search (BFS)");
        System.out.println("============================================================");

        Graph g2 = buildGraph();
        BreadthFirstSearch bfs = new BreadthFirstSearch(g2, 0);

        System.out.print("BFS Visit Order (from A): ");
        printVisitOrder(g2, 0, "BFS");

        System.out.println();
        System.out.println("============================================================");

        // --------------------------------------------------------
        // TASK 4 & 5 – Dijkstra's Algorithm (Scottish Road Network)
        // --------------------------------------------------------
        System.out.println("  TASK 4 & 5 – Dijkstra's Algorithm (Scottish Road Network)");
        System.out.println("  Finding shortest path: Edinburgh -> Dundee");
        System.out.println("============================================================");

        runScottishRoadNetwork();
    }

    /**
     * Build the graph from Task 1.
     * Vertices: A=0, B=1, C=2, D=3, E=4, F=5, G=6
     * Adjacency lists match exactly the assignment specification.
     */
    private static Graph buildGraph() {
        // 7 vertices: A B C D E F G
        Graph g = new Graph(7);

        // A(0): C(2) B(1) D(3)
        g.addEdge(0, 2);
        g.addEdge(0, 1);
        g.addEdge(0, 3);

        // B(1): A(0) C(2) E(4) G(6)
        g.addEdge(1, 2);
        g.addEdge(1, 4);
        g.addEdge(1, 6);

        // C(2): A(0) B(1) D(3)
        g.addEdge(2, 3);

        // D(3): C(2) A(0)  -- already added above

        // E(4): G(6) F(5) B(1)
        g.addEdge(4, 6);
        g.addEdge(4, 5);

        // F(5): G(6) E(4) -- already added above
        g.addEdge(5, 6);

        // G(6): F(5) B(1) -- already added above

        return g;
    }

    /**
     * Print visit order for DFS or BFS by re-running a simple traversal
     * just for the summary line.
     */
    private static void printVisitOrder(Graph g, int source, String type) {
        boolean[] visited = new boolean[g.getVertices()];
        StringBuilder order = new StringBuilder();

        if (type.equals("DFS")) {
            dfsOrder(g, source, visited, order);
        } else {
            bfsOrder(g, source, visited, order);
        }

        // Remove trailing " -> "
        System.out.println(order.toString().trim().replaceAll(" ->$", ""));
    }

    private static void dfsOrder(Graph g, int v, boolean[] visited, StringBuilder sb) {
        visited[v] = true;
        sb.append(DepthFirstSearch.vertexName(v)).append(" -> ");
        for (int w : g.getAdjList(v)) {
            if (!visited[w]) {
                dfsOrder(g, w, visited, sb);
            }
        }
    }

    private static void bfsOrder(Graph g, int source, boolean[] visited, StringBuilder sb) {
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        visited[source] = true;
        queue.add(source);
        while (!queue.isEmpty()) {
            int v = queue.poll();
            sb.append(BreadthFirstSearch.vertexName(v)).append(" -> ");
            for (int w : g.getAdjList(v)) {
                if (!visited[w]) {
                    visited[w] = true;
                    queue.add(w);
                }
            }
        }
    }

    /**
     * Task 4 & 5: Scottish Road Network
     *
     * Cities (indices):
     *   0 = Edinburgh
     *   1 = Stirling
     *   2 = Perth
     *   3 = Dundee
     *   4 = Glasgow
     *   5 = Kinross
     *   6 = Kirkcaldy
     *
     * Approximate road distances in miles between connected cities.
     * (Based on a representative Scottish road network for the assignment.)
     */
    private static void runScottishRoadNetwork() {
        String[] cities = {
                "Edinburgh",   // 0
                "Stirling",    // 1
                "Perth",       // 2
                "Dundee",      // 3
                "Glasgow",     // 4
                "Kinross",     // 5
                "Kirkcaldy"    // 6
        };

        int n = cities.length;

        // Adjacency matrix: graph[u][v] = road distance in miles (0 = no direct road)
        double[][] graph = new double[n][n];

        // Edinburgh(0) connections
        graph[0][1] = 36;  // Edinburgh -> Stirling
        graph[1][0] = 36;
        graph[0][4] = 47;  // Edinburgh -> Glasgow
        graph[4][0] = 47;
        graph[0][5] = 18;  // Edinburgh -> Kinross
        graph[5][0] = 18;
        graph[0][6] = 14;  // Edinburgh -> Kirkcaldy
        graph[6][0] = 14;

        // Stirling(1) connections
        graph[1][2] = 33;  // Stirling -> Perth
        graph[2][1] = 33;
        graph[1][4] = 26;  // Stirling -> Glasgow
        graph[4][1] = 26;
        graph[1][5] = 22;  // Stirling -> Kinross
        graph[5][1] = 22;

        // Perth(2) connections
        graph[2][3] = 22;  // Perth -> Dundee
        graph[3][2] = 22;
        graph[2][5] = 18;  // Perth -> Kinross
        graph[5][2] = 18;

        // Dundee(3) connections
        graph[3][6] = 31;  // Dundee -> Kirkcaldy
        graph[6][3] = 31;

        // Kinross(5) connections
        graph[5][6] = 14;  // Kinross -> Kirkcaldy
        graph[6][5] = 14;

        // Source = Edinburgh (0), Destination = Dundee (3)
        int source = 0;
        int destination = 3;

        DijkstraShortestPath dijkstra = new DijkstraShortestPath(n, cities);
        dijkstra.run(graph, source);
        dijkstra.printShortestPath(destination);
    }
}