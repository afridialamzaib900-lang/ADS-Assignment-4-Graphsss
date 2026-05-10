import java.util.LinkedList;

/**
 * Graph represented using an adjacency list.
 * Supports both directed and undirected graphs.
 */
public class Graph {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    // Constructor
    @SuppressWarnings("unchecked")
    public Graph(int vertices) {
        this.vertices = vertices;
        adjList = new LinkedList[vertices];
        for (int i = 0; i < vertices; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    // Add an undirected edge
    public void addEdge(int u, int v) {
        adjList[u].add(v);
        adjList[v].add(u);
    }

    public int getVertices() {
        return vertices;
    }

    public LinkedList<Integer> getAdjList(int v) {
        return adjList[v];
    }
}
 