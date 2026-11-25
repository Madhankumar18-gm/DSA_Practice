package Day24_ShortestPathsAndMST;

import java.util.*;

/**
 * LeetCode 1514: Path with Maximum Probability
 *
 * Complexity:
 * - Bellman-Ford Relaxation: O(V * E) time, O(V) space.
 * - Max-Heap Dijkstra: O(E log V) time, O(V + E) space.
 */
public class PathWithMaximumProbability {

    public static double maxProbabilityBellmanFord(int n, int[][] edges, double[] succProb, int start, int end) {
        double[] prob = new double[n];
        prob[start] = 1.0;
        for (int i = 0; i < n - 1; i++) {
            boolean updated = false;
            for (int j = 0; j < edges.length; j++) {
                int u = edges[j][0], v = edges[j][1];
                double p = succProb[j];
                if (prob[u] * p > prob[v]) {
                    prob[v] = prob[u] * p;
                    updated = true;
                }
                if (prob[v] * p > prob[u]) {
                    prob[u] = prob[v] * p;
                    updated = true;
                }
            }
            if (!updated) break;
        }
        return prob[end];
    }

    public static double maxProbabilityDijkstra(int n, int[][] edges, double[] succProb, int start, int end) {
        List<List<double[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < edges.length; i++) {
            adj.get(edges[i][0]).add(new double[]{edges[i][1], succProb[i]});
            adj.get(edges[i][1]).add(new double[]{edges[i][0], succProb[i]});
        }
        double[] prob = new double[n];
        prob[start] = 1.0;
        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[1], a[1]));
        pq.offer(new double[]{start, 1.0});
        while (!pq.isEmpty()) {
            double[] cur = pq.poll();
            int u = (int) cur[0];
            double p = cur[1];
            if (u == end) return p;
            if (p < prob[u]) continue;
            for (double[] e : adj.get(u)) {
                int v = (int) e[0];
                double nextP = p * e[1];
                if (nextP > prob[v]) {
                    prob[v] = nextP;
                    pq.offer(new double[]{v, nextP});
                }
            }
        }
        return 0.0;
    }

    public static void main(String[] args) {
        int[][] e1 = {{0, 1}, {1, 2}, {0, 2}};
        double[] p1 = {0.5, 0.5, 0.2};
        assert Math.abs(maxProbabilityBellmanFord(3, e1, p1, 0, 2) - 0.25) < 1e-6 : "BF failed";
        assert Math.abs(maxProbabilityDijkstra(3, e1, p1, 0, 2) - 0.25) < 1e-6 : "Dijkstra failed";
        assert maxProbabilityDijkstra(3, new int[][]{{0, 1}}, new double[]{0.5}, 0, 2) == 0.0 : "Unreachable";

        System.out.println("Execution completed successfully for PathWithMaximumProbability.");
    }
}
