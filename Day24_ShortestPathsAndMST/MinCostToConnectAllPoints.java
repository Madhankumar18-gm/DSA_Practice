package Day24_ShortestPathsAndMST;

import java.util.*;

/**
 * LeetCode 1584: Min Cost to Connect All Points
 *
 * Complexity:
 * - Kruskal's MST + DSU: O(N^2 log N) time, O(N^2) space.
 * - Prim's MST Dense Optimized: O(N^2) time, O(N) space.
 */
public class MinCostToConnectAllPoints {

    public static int minCostKruskal(int[][] points) {
        if (points == null || points.length <= 1) return 0;
        int n = points.length;
        List<int[]> edges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int w = Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1]);
                edges.add(new int[]{w, i, j});
            }
        }
        edges.sort((a, b) -> Integer.compare(a[0], b[0]));
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        int cost = 0, used = 0;
        for (int[] e : edges) {
            int ru = find(parent, e[1]), rv = find(parent, e[2]);
            if (ru != rv) {
                parent[ru] = rv;
                cost += e[0];
                if (++used == n - 1) break;
            }
        }
        return cost;
    }

    private static int find(int[] p, int i) {
        while (p[i] != i) {
            p[i] = p[p[i]];
            i = p[i];
        }
        return i;
    }

    public static int minCostPrim(int[][] points) {
        if (points == null || points.length <= 1) return 0;
        int n = points.length;
        boolean[] inMST = new boolean[n];
        int[] minDist = new int[n];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[0] = 0;
        int totalCost = 0;
        for (int iter = 0; iter < n; iter++) {
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!inMST[i] && (u == -1 || minDist[i] < minDist[u])) u = i;
            }
            inMST[u] = true;
            totalCost += minDist[u];
            for (int v = 0; v < n; v++) {
                if (!inMST[v]) {
                    int w = Math.abs(points[u][0] - points[v][0]) + Math.abs(points[u][1] - points[v][1]);
                    minDist[v] = Math.min(minDist[v], w);
                }
            }
        }
        return totalCost;
    }

    public static void main(String[] args) {
        int[][] p1 = {{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}};
        assert minCostKruskal(p1) == 20 : "Kruskal failed";
        assert minCostPrim(p1) == 20 : "Prim failed";
        int[][] p2 = {{3, 12}, {-2, 5}, {-4, 1}};
        assert minCostPrim(p2) == 18 : "3-point MST failed";
        assert minCostPrim(new int[][]{{0, 0}}) == 0 : "Single point";
        assert minCostPrim(null) == 0 : "Null input";

        System.out.println("Execution completed successfully for MinCostToConnectAllPoints.");
    }
}
