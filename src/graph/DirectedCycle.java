package graph;

public class DirectedCycle {
    private final boolean[] marked, onStack;
    private boolean cycle;
    public DirectedCycle(Digraph G) {
        marked = new boolean[G.V()];
        onStack = new boolean[G.V()];
        for (int v = 0; v < G.V(); v++)
            if (!marked[v] && !cycle) dfs(G, v);
    }
    private void dfs(Digraph G, int v) {
        marked[v] = true;
        onStack[v] = true;
        for (int w : G.adj(v)) {
            if (cycle) break;
            if (!marked[w]) dfs(G, w);
            else if (onStack[w]) cycle = true;
        }
        onStack[v] = false;
    }
    public boolean hasCycle() { return cycle; }
}
