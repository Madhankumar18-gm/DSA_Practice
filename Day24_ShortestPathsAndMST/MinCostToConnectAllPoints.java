package Day24_ShortestPathsAndMST;

import java.util.*;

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

    public static void main(String[] args) {
        int[][] p1 = {{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}};
        assert minCostKruskal(p1) == 20 : "Kruskal failed";
    }
}
