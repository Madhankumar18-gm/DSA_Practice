package Day24_ShortestPathsAndMST;

import java.util.*;

/**
 * LeetCode 1334: Find the City With the Smallest Number of Neighbors at a Threshold Distance
 *
 * Complexity:
 * - Floyd-Warshall All-Pairs: O(N^3) time, O(N^2) space.
 * - Repeated Dijkstra: O(N * E log N) time, O(N + E) space.
 */
public class FindCityWithSmallestNeighbors {

    public static int findTheCityFloydWarshall(int n, int[][] edges, int distanceThreshold) {
        int[][] dist = new int[n][n];
        int INF = 1_000_000_000;
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }
        for (int[] e : edges) {
            dist[e[0]][e[1]] = Math.min(dist[e[0]][e[1]], e[2]);
            dist[e[1]][e[0]] = Math.min(dist[e[1]][e[0]], e[2]);
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }
        int bestCity = -1, minCount = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (i != j && dist[i][j] <= distanceThreshold) count++;
            }
            if (count <= minCount) {
                minCount = count;
                bestCity = i;
            }
        }
        return bestCity;
    }

    public static int findTheCityDijkstra(int n, int[][] edges, int distanceThreshold) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }
        int bestCity = -1, minCount = Integer.MAX_VALUE;
        for (int src = 0; src < n; src++) {
            int count = countReachableDijkstra(n, adj, src, distanceThreshold);
            if (count <= minCount) {
                minCount = count;
                bestCity = src;
            }
        }
        return bestCity;
    }

    private static int countReachableDijkstra(int n, List<List<int[]>> adj, int src, int limit) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{src, 0});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int u = cur[0], d = cur[1];
            if (d > dist[u]) continue;
            for (int[] e : adj.get(u)) {
                if (d + e[1] < dist[e[0]] && d + e[1] <= limit) {
                    dist[e[0]] = d + e[1];
                    pq.offer(new int[]{e[0], dist[e[0]]});
                }
            }
        }
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (i != src && dist[i] <= limit) cnt++;
        }
        return cnt;
    }

    public static void main(String[] args) {
        int[][] e1 = {{0, 1, 3}, {1, 2, 1}, {1, 3, 4}, {2, 3, 1}};
        assert findTheCityFloydWarshall(4, e1, 4) == 3 : "Floyd failed";
        assert findTheCityDijkstra(4, e1, 4) == 3 : "Dijkstra failed";
        int[][] e2 = {{0, 1, 2}, {0, 4, 8}, {1, 2, 3}, {1, 4, 2}, {2, 3, 1}, {3, 4, 1}};
        assert findTheCityDijkstra(5, e2, 2) == 0 : "5 cities failed";
        assert findTheCityDijkstra(2, new int[][]{}, 5) == 1 : "Tie break selects largest city index";

        System.out.println("Execution completed successfully for FindCityWithSmallestNeighbors.");
    }
}
