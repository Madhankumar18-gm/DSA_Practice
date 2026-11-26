package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

public class RedundantConnection {

    public static int[] findRedundantConnectionDFS(int[][] edges) {
        int n = edges.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            if (hasPath(e[0], e[1], adj, new boolean[n + 1])) return e;
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        return new int[0];
    }

    private static boolean hasPath(int u, int target, List<List<Integer>> adj, boolean[] vis) {
        if (u == target) return true;
        vis[u] = true;
        for (int v : adj.get(u)) {
            if (!vis[v] && hasPath(v, target, adj, vis)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] e1 = {{1, 2}, {1, 3}, {2, 3}};
        assert Arrays.equals(findRedundantConnectionDFS(e1), new int[]{2, 3}) : "DFS failed";
    }
}
