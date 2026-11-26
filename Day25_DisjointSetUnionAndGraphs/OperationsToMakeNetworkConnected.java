package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

public class OperationsToMakeNetworkConnected {

    public static int makeConnectedDFS(int n, int[][] connections) {
        if (connections == null || connections.length < n - 1) return -1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] c : connections) {
            adj.get(c[0]).add(c[1]);
            adj.get(c[1]).add(c[0]);
        }
        boolean[] vis = new boolean[n];
        int components = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                components++;
                dfsNet(i, adj, vis);
            }
        }
        return components - 1;
    }

    private static void dfsNet(int u, List<List<Integer>> adj, boolean[] vis) {
        vis[u] = true;
        for (int v : adj.get(u)) {
            if (!vis[v]) dfsNet(v, adj, vis);
        }
    }

    public static void main(String[] args) {
        assert makeConnectedDFS(4, new int[][]{{0, 1}, {0, 2}, {1, 2}}) == 1 : "DFS 4 nodes";
    }
}
