package graph;
import java.util.*;

public class Digraph {
    private final int V;
    private final List<List<Integer>> adj = new ArrayList<>();
    public Digraph(int V) {
        this.V = V;
        for (int v = 0; v < V; v++) adj.add(new ArrayList<>());
    }
    public int V() { return V; }
    public void addEdge(int v, int w) { adj.get(v).add(w); }
    public Iterable<Integer> adj(int v) { return adj.get(v); }
}
