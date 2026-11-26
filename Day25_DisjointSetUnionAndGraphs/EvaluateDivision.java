package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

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

    public static void main(String[] args) {
        List<List<String>> eq = Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("b", "c"));
        double[] val = {2.0, 3.0};
        List<List<String>> q = Arrays.asList(Arrays.asList("a", "c"), Arrays.asList("b", "a"), Arrays.asList("a", "e"));
        double[] res1 = calcEquationDFS(eq, val, q);
        assert Math.abs(res1[0] - 6.0) < 1e-6 && res1[2] == -1.0 : "DFS failed";
    }
}
