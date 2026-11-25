package Day24_ShortestPathsAndMST;

import java.util.*;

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

    public static void main(String[] args) {
        int[][] e1 = {{0, 1}, {1, 2}, {0, 2}};
        double[] p1 = {0.5, 0.5, 0.2};
        assert Math.abs(maxProbabilityBellmanFord(3, e1, p1, 0, 2) - 0.25) < 1e-6 : "BF failed";
    }
}
