package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

/**
 * LeetCode 684: Redundant Connection
 *
 * Complexity:
 * - DFS Path Check Per Edge: O(N^2) time, O(N) space.
 * - Disjoint Set Union (Path Compression + Rank): O(N * alpha(N)) time, O(N) space.
 */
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

    public static int[] findRedundantConnectionDSU(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        int[] rank = new int[n + 1];
        for (int i = 1; i <= n; i++) parent[i] = i;
        for (int[] e : edges) {
            if (!union(parent, rank, e[0], e[1])) return e;
        }
        return new int[0];
    }

    private static int find(int[] p, int x) {
        if (p[x] != x) p[x] = find(p, p[x]);
        return p[x];
    }

    private static boolean union(int[] p, int[] rank, int a, int b) {
        int ra = find(p, a), rb = find(p, b);
        if (ra == rb) return false;
        if (rank[ra] < rank[rb]) p[ra] = rb;
        else if (rank[rb] < rank[ra]) p[rb] = ra;
        else { p[rb] = ra; rank[ra]++; }
        return true;
    }

    public static void main(String[] args) {
        int[][] e1 = {{1, 2}, {1, 3}, {2, 3}};
        assert Arrays.equals(findRedundantConnectionDFS(e1), new int[]{2, 3}) : "DFS failed";
        assert Arrays.equals(findRedundantConnectionDSU(e1), new int[]{2, 3}) : "DSU failed";
        int[][] e2 = {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}};
        assert Arrays.equals(findRedundantConnectionDSU(e2), new int[]{1, 4}) : "Cycle [1,4] failed";
        assert Arrays.equals(findRedundantConnectionDSU(new int[][]{{1, 2}, {1, 2}}), new int[]{1, 2}) : "Parallel edge";

        System.out.println("Execution completed successfully for RedundantConnection.");
    }
}
