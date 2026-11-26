package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

/**
 * LeetCode 399: Evaluate Division
 *
 * Complexity:
 * - Graph DFS Ratio Search: O(Q * (V + E)) time, O(V + E) space.
 */
public class EvaluateDivision {

    public static double[] calcEquationDFS(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();
        for (int i = 0; i < equations.size(); i++) {
            String u = equations.get(i).get(0), v = equations.get(i).get(1);
            double w = values[i];
            graph.computeIfAbsent(u, k -> new HashMap<>()).put(v, w);
            graph.computeIfAbsent(v, k -> new HashMap<>()).put(u, 1.0 / w);
        }
        double[] ans = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            String s = queries.get(i).get(0), t = queries.get(i).get(1);
            if (!graph.containsKey(s) || !graph.containsKey(t)) ans[i] = -1.0;
            else if (s.equals(t)) ans[i] = 1.0;
            else ans[i] = dfsRatio(s, t, 1.0, graph, new HashSet<>());
        }
        return ans;
    }

    private static double dfsRatio(String cur, String target, double prod, Map<String, Map<String, Double>> g, Set<String> vis) {
        if (cur.equals(target)) return prod;
        vis.add(cur);
        for (Map.Entry<String, Double> e : g.get(cur).entrySet()) {
            if (!vis.contains(e.getKey())) {
                double res = dfsRatio(e.getKey(), target, prod * e.getValue(), g, vis);
                if (res != -1.0) return res;
            }
        }
        return -1.0;
    }

    public static double[] calcEquationBFS(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();
        for (int i = 0; i < equations.size(); i++) {
            String u = equations.get(i).get(0), v = equations.get(i).get(1);
            double w = values[i];
            graph.computeIfAbsent(u, k -> new HashMap<>()).put(v, w);
            graph.computeIfAbsent(v, k -> new HashMap<>()).put(u, 1.0 / w);
        }
        double[] ans = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            ans[i] = bfsRatio(queries.get(i).get(0), queries.get(i).get(1), graph);
        }
        return ans;
    }

    private static double bfsRatio(String src, String dst, Map<String, Map<String, Double>> g) {
        if (!g.containsKey(src) || !g.containsKey(dst)) return -1.0;
        Queue<String> nq = new ArrayDeque<>();
        Queue<Double> pq = new ArrayDeque<>();
        Set<String> vis = new HashSet<>();
        nq.offer(src); pq.offer(1.0); vis.add(src);
        while (!nq.isEmpty()) {
            String u = nq.poll();
            double p = pq.poll();
            if (u.equals(dst)) return p;
            for (Map.Entry<String, Double> e : g.get(u).entrySet()) {
                if (vis.add(e.getKey())) {
                    nq.offer(e.getKey());
                    pq.offer(p * e.getValue());
                }
            }
        }
        return -1.0;
    }

    public static void main(String[] args) {
        List<List<String>> eq = Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("b", "c"));
        double[] val = {2.0, 3.0};
        List<List<String>> q = Arrays.asList(Arrays.asList("a", "c"), Arrays.asList("b", "a"), Arrays.asList("a", "e"));
        double[] res1 = calcEquationDFS(eq, val, q);
        assert Math.abs(res1[0] - 6.0) < 1e-6 && res1[2] == -1.0 : "DFS failed";
        double[] res2 = calcEquationBFS(eq, val, q);
        assert Math.abs(res2[0] - 6.0) < 1e-6 && Math.abs(res2[1] - 0.5) < 1e-6 : "BFS failed";
        double[] self = calcEquationBFS(eq, val, Collections.singletonList(Arrays.asList("a", "a")));
        assert Math.abs(self[0] - 1.0) < 1e-6 : "Self division = 1";

        System.out.println("Execution completed successfully for EvaluateDivision.");
    }
}
