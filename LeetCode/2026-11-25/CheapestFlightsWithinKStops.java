package Day24_ShortestPathsAndMST;

import java.util.*;

/**
 * LeetCode 787: Cheapest Flights Within K Stops
 *
 * Complexity:
 * - Bellman-Ford (K+1 Iterations): O(K * E) time, O(V) space.
 * - Level-Bounded BFS Relaxation: O(K * E) time, O(V + E) space.
 */
public class CheapestFlightsWithinKStops {

    public static int findCheapestPriceBellmanFord(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        for (int i = 0; i <= k; i++) {
            int[] next = dist.clone();
            for (int[] f : flights) {
                if (dist[f[0]] != Integer.MAX_VALUE) {
                    next[f[1]] = Math.min(next[f[1]], dist[f[0]] + f[2]);
                }
            }
            dist = next;
        }
        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }

    public static int findCheapestPriceBFS(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] f : flights) adj.get(f[0]).add(new int[]{f[1], f[2]});
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{src, 0});
        int stops = 0;
        while (!q.isEmpty() && stops <= k) {
            int sz = q.size();
            for (int i = 0; i < sz; i++) {
                int[] cur = q.poll();
                for (int[] edge : adj.get(cur[0])) {
                    int next = edge[0], cost = cur[1] + edge[1];
                    if (cost < dist[next]) {
                        dist[next] = cost;
                        q.offer(new int[]{next, cost});
                    }
                }
            }
            stops++;
        }
        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }

    public static void main(String[] args) {
        int[][] f1 = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        assert findCheapestPriceBellmanFord(4, f1, 0, 3, 1) == 700 : "BF 1 stop failed";
        assert findCheapestPriceBFS(4, f1, 0, 3, 1) == 700 : "BFS 1 stop failed";
        assert findCheapestPriceBFS(4, f1, 0, 3, 2) == 400 : "BFS 2 stops failed";
        assert findCheapestPriceBFS(3, new int[][]{{0, 1, 100}}, 0, 2, 1) == -1 : "Unreachable";
        assert findCheapestPriceBFS(2, new int[][]{{0, 1, 50}}, 0, 0, 0) == 0 : "Same source and dest";

        System.out.println("Execution completed successfully for CheapestFlightsWithinKStops.");
    }
}
