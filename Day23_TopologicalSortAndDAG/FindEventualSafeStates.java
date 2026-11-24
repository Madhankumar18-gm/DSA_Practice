package Day23_TopologicalSortAndDAG;

import java.util.*;

public class FindEventualSafeStates {

    public static List<Integer> eventualSafeNodesDFS(int[][] graph) {
        List<Integer> res = new ArrayList<>();
        if (graph == null) return res;
        int n = graph.length;
        int[] state = new int[n]; // 0=unvisited, 1=visiting, 2=safe
        for (int i = 0; i < n; i++) {
            if (isSafe(i, graph, state)) res.add(i);
        }
        return res;
    }

    private static boolean isSafe(int u, int[][] graph, int[] state) {
        if (state[u] != 0) return state[u] == 2;
        state[u] = 1;
        for (int v : graph[u]) {
            if (!isSafe(v, graph, state)) return false;
        }
        state[u] = 2;
        return true;
    }

    public static void main(String[] args) {
        int[][] g1 = {{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}};
        assert Arrays.asList(2, 4, 5, 6).equals(eventualSafeNodesDFS(g1)) : "DFS failed";
    }
}
