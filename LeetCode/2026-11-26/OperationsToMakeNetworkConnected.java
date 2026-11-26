package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

/**
 * LeetCode 1319: Number of Operations to Make Network Connected
 *
 * Complexity:
 * - DFS Component Count: O(V + E) time, O(V + E) space.
 * - Union-Find: O(E * alpha(V)) time, O(V) space.
 */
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

    public static int makeConnectedDSU(int n, int[][] connections) {
        if (connections == null || connections.length < n - 1) return -1;
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        int components = n;
        for (int[] c : connections) {
            int ru = findNode(parent, c[0]), rv = findNode(parent, c[1]);
            if (ru != rv) {
                parent[ru] = rv;
                components--;
            }
        }
        return components - 1;
    }

    private static int findNode(int[] p, int i) {
        if (p[i] != i) p[i] = findNode(p, p[i]);
        return p[i];
    }

    public static void main(String[] args) {
        assert makeConnectedDFS(4, new int[][]{{0, 1}, {0, 2}, {1, 2}}) == 1 : "DFS 4 nodes";
        assert makeConnectedDSU(6, new int[][]{{0,1},{0,2},{0,3},{1,2},{1,3}}) == 2 : "DSU 6 nodes";
        assert makeConnectedDSU(6, new int[][]{{0,1},{0,2},{0,3},{1,2}}) == -1 : "Insufficient cables";

        System.out.println("Execution completed successfully for OperationsToMakeNetworkConnected.");
    }
}
