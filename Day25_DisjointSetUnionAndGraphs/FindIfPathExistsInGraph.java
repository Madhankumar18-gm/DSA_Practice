package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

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

    public static void main(String[] args) {
        assert validPathBFS(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}, 0, 2) : "BFS failed";
    }
}
