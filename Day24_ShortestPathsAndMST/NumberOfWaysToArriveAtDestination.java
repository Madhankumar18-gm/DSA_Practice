package Day24_ShortestPathsAndMST;

import java.util.*;

/**
 * LeetCode 1976: Number of Ways to Arrive at Destination
 *
 * Complexity:
 * - Dijkstra Shortest Distance + Path DP: O(E log V) time, O(V + E) space.
 */
public class NumberOfWaysToArriveAtDestination {

    private static final int MOD = 1_000_000_007;

    public static int countPathsDijkstra(int n, int[][] roads) {
        if (n <= 1) return n;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] r : roads) {
            adj.get(r[0]).add(new int[]{r[1], r[2]});
            adj.get(r[1]).add(new int[]{r[0], r[2]});
        }
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        long[] ways = new long[n];
        dist[0] = 0;
        ways[0] = 1;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.offer(new long[]{0L, 0});
        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int u = (int) cur[1];
            if (d > dist[u]) continue;
            for (int[] e : adj.get(u)) {
                int v = e[0];
                long nd = d + e[1];
                if (nd < dist[v]) {
                    dist[v] = nd;
                    ways[v] = ways[u];
                    pq.offer(new long[]{nd, v});
                } else if (nd == dist[v]) {
                    ways[v] = (ways[v] + ways[u]) % MOD;
                }
            }
        }
        return (int) ways[n - 1];
    }

    public static long shortestTime(int n, int[][] roads) {
        if (n <= 1) return 0;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] r : roads) {
            adj.get(r[0]).add(new int[]{r[1], r[2]});
            adj.get(r[1]).add(new int[]{r[0], r[2]});
        }
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[0] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.offer(new long[]{0L, 0});
        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            if (cur[0] > dist[(int) cur[1]]) continue;
            for (int[] e : adj.get((int) cur[1])) {
                if (cur[0] + e[1] < dist[e[0]]) {
                    dist[e[0]] = cur[0] + e[1];
                    pq.offer(new long[]{dist[e[0]], e[0]});
                }
            }
        }
        return dist[n - 1];
    }

    public static void main(String[] args) {
        int[][] r1 = {{0,6,7},{0,1,2},{1,2,3},{1,3,3},{6,3,3},{3,5,1},{6,5,1},{2,5,1},{0,4,5},{4,6,2}};
        assert countPathsDijkstra(7, r1) == 4 : "Ways count failed";
        assert shortestTime(7, r1) == 7 : "Shortest time should be 7";
        assert countPathsDijkstra(2, new int[][]{{0, 1, 10}}) == 1 : "Two nodes";
        assert countPathsDijkstra(1, new int[][]{}) == 1 : "Single node";

        System.out.println("Execution completed successfully for NumberOfWaysToArriveAtDestination.");
    }
}
