import java.util.*;


public class DijkstraShortestPath {

    private double[] distTo;   // distTo[v] = shortest distance from source to v
    private int[] prev;        // prev[v] = previous vertex on shortest path to v
    private boolean[] visited; // visited[v] = true if vertex v is finalized

    private int numVertices;
    private String[] cityNames; // city name labels

    public DijkstraShortestPath(int numVertices, String[] cityNames) {
        this.numVertices = numVertices;
        this.cityNames = cityNames;
        distTo = new double[numVertices];
        prev = new int[numVertices];
        visited = new boolean[numVertices];

        Arrays.fill(distTo, Double.MAX_VALUE);
        Arrays.fill(prev, -1);
    }

    /**
     * Run Dijkstra from the given source vertex.
     * graph[u][v] = edge weight (0 means no direct edge)
     */
    public void run(double[][] graph, int source) {
        distTo[source] = 0;

        // Priority queue: stores (distance, vertex)
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingDouble(a -> distTo[a[0]]));
        pq.offer(new int[]{source});

        System.out.println("=== Dijkstra's Algorithm Trace ===");
        System.out.println("Source: " + cityNames[source]);
        System.out.println();

        while (!pq.isEmpty()) {
            int u = pq.poll()[0];

            if (visited[u]) continue;
            visited[u] = true;

            System.out.printf("Processing: %-15s | Current distance: %.1f miles%n",
                    cityNames[u], distTo[u]);

            for (int v = 0; v < numVertices; v++) {
                if (graph[u][v] > 0 && !visited[v]) {
                    double newDist = distTo[u] + graph[u][v];
                    if (newDist < distTo[v]) {
                        distTo[v] = newDist;
                        prev[v] = u;
                        pq.offer(new int[]{v});
                        System.out.printf("  -> Relax edge to %-12s | New distance: %.1f miles%n",
                                cityNames[v], newDist);
                    }
                }
            }
        }
        System.out.println();
    }

    // Print the shortest path from source to destination
    public void printShortestPath(int destination) {
        System.out.println("=== Shortest Path Result ===");

        if (distTo[destination] == Double.MAX_VALUE) {
            System.out.println("No path found to " + cityNames[destination]);
            return;
        }

        // Reconstruct path by backtracking through prev[]
        List<Integer> path = new ArrayList<>();
        for (int v = destination; v != -1; v = prev[v]) {
            path.add(v);
        }
        Collections.reverse(path);

        System.out.print("Path: ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(cityNames[path.get(i)]);
            if (i < path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
        System.out.printf("Total distance: %.1f miles%n", distTo[destination]);
    }
}