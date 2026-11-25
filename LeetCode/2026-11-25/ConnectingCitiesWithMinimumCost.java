package Day24_ShortestPathsAndMST;

import java.util.*;

/**
 * LeetCode 1135: Connecting Cities With Minimum Cost
 *
 * Complexity:
 * - Kruskal's MST: O(E log E) time, O(V) DSU space.
 * - Prim's Min-Heap MST: O(E log V) time, O(V + E) space.
 */
public class ConnectingCitiesWithMinimumCost {

    public static int minimumCostKruskal(int n, int[][] connections) {
        if (n <= 1) return 0;
        if (connections == null || connections.length < n - 1) return -1;
        int[][] sorted = connections.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[2], b[2]));
        int[] parent = new int[n + 1];
        for (int i = 1; i <= n; i++) parent[i] = i;
        int cost = 0, components = n;
        for (int[] c : sorted) {
            int ru = findRoot(parent, c[0]), rv = findRoot(parent, c[1]);
            if (ru != rv) {
                parent[ru] = rv;
                cost += c[2];
                if (--components == 1) return cost;
            }
        }
        return -1;
    }

    private static int findRoot(int[] p, int i) {
        while (p[i] != i) {
            p[i] = p[p[i]];
            i = p[i];
        }
        return i;
    }

    public static int minimumCostPrim(int n, int[][] connections) {
        if (n <= 1) return 0;
        if (connections == null || connections.length < n - 1) return -1;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        for (int[] c : connections) {
            adj.get(c[0]).add(new int[]{c[1], c[2]});
            adj.get(c[1]).add(new int[]{c[0], c[2]});
        }
        boolean[] vis = new boolean[n + 1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{1, 0});
        int cost = 0, visitedCount = 0;
        while (!pq.isEmpty() && visitedCount < n) {
            int[] cur = pq.poll();
            int u = cur[0];
            if (vis[u]) continue;
            vis[u] = true;
            visitedCount++;
            cost += cur[1];
            for (int[] e : adj.get(u)) {
                if (!vis[e[0]]) pq.offer(new int[]{e[0], e[1]});
            }
        }
        return visitedCount == n ? cost : -1;
    }

    public static void main(String[] args) {
        int[][] c1 = {{1, 2, 5}, {1, 3, 6}, {2, 3, 1}};
        assert minimumCostKruskal(3, c1) == 6 : "Kruskal failed";
        assert minimumCostPrim(3, c1) == 6 : "Prim failed";
        assert minimumCostPrim(4, new int[][]{{1, 2, 3}, {3, 4, 4}}) == -1 : "Disconnected MST returns -1";
        assert minimumCostPrim(1, new int[][]{}) == 0 : "Single city cost 0";

        System.out.println("Execution completed successfully for ConnectingCitiesWithMinimumCost.");
    }
}
