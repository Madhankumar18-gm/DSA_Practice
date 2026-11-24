package Day23_TopologicalSortAndDAG;

import java.util.*;

/**
 * LeetCode 802: Find Eventual Safe States
 *
 * Complexity:
 * - Three-Color DFS Cycle Check: O(V + E) time, O(V) recursion space.
 * - Reverse Graph Kahn's BFS: O(V + E) time, O(V + E) space.
 */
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

    public static List<Integer> eventualSafeNodesBFS(int[][] graph) {
        List<Integer> res = new ArrayList<>();
        if (graph == null) return res;
        int n = graph.length;
        List<List<Integer>> rev = new ArrayList<>();
        for (int i = 0; i < n; i++) rev.add(new ArrayList<>());
        int[] outdegree = new int[n];
        for (int u = 0; u < n; u++) {
            outdegree[u] = graph[u].length;
            for (int v : graph[u]) rev.get(v).add(u);
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (outdegree[i] == 0) q.offer(i);
        }
        boolean[] safe = new boolean[n];
        while (!q.isEmpty()) {
            int u = q.poll();
            safe[u] = true;
            for (int prev : rev.get(u)) {
                if (--outdegree[prev] == 0) q.offer(prev);
            }
        }
        for (int i = 0; i < n; i++) {
            if (safe[i]) res.add(i);
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] g1 = {{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}};
        assert Arrays.asList(2, 4, 5, 6).equals(eventualSafeNodesDFS(g1)) : "DFS failed";
        assert Arrays.asList(2, 4, 5, 6).equals(eventualSafeNodesBFS(g1)) : "BFS failed";
        int[][] g2 = {{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}};
        assert Collections.singletonList(4).equals(eventualSafeNodesBFS(g2)) : "Only node 4 safe";
        assert eventualSafeNodesBFS(new int[][]{}).isEmpty() : "Empty graph";
        assert eventualSafeNodesBFS(null).isEmpty() : "Null graph";

        System.out.println("Execution completed successfully for FindEventualSafeStates.");
    }
}
