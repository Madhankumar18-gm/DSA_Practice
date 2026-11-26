package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

/**
 * LeetCode 1971: Find if Path Exists in Graph
 *
 * Complexity:
 * - BFS Queue Traversal: O(V + E) time, O(V + E) space.
 * - Disjoint Set Union: O(E * alpha(V)) time, O(V) space.
 */
public class FindIfPathExistsInGraph {

    public static boolean validPathBFS(int n, int[][] edges, int source, int destination) {
        if (source == destination) return true;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        boolean[] vis = new boolean[n];
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(source);
        vis[source] = true;
        while (!q.isEmpty()) {
            int u = q.poll();
            if (u == destination) return true;
            for (int v : adj.get(u)) {
                if (!vis[v]) {
                    vis[v] = true;
                    q.offer(v);
                }
            }
        }
        return false;
    }

    public static boolean validPathDSU(int n, int[][] edges, int source, int destination) {
        if (source == destination) return true;
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (int[] e : edges) {
            int ru = findP(parent, e[0]), rv = findP(parent, e[1]);
            if (ru != rv) parent[ru] = rv;
        }
        return findP(parent, source) == findP(parent, destination);
    }

    private static int findP(int[] p, int i) {
        if (p[i] != i) p[i] = findP(p, p[i]);
        return p[i];
    }

    public static void main(String[] args) {
        assert validPathBFS(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}, 0, 2) : "BFS failed";
        assert !validPathDSU(6, new int[][]{{0,1},{0,2},{3,5},{5,4},{4,3}}, 0, 5) : "Disconnected failed";
        assert validPathDSU(1, new int[][]{}, 0, 0) : "Same source and dest";

        System.out.println("Execution completed successfully for FindIfPathExistsInGraph.");
    }
}
