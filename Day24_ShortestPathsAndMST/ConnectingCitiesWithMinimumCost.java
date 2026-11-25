package Day24_ShortestPathsAndMST;

import java.util.*;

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

    public static void main(String[] args) {
        int[][] c1 = {{1, 2, 5}, {1, 3, 6}, {2, 3, 1}};
        assert minimumCostKruskal(3, c1) == 6 : "Kruskal failed";
    }
}
