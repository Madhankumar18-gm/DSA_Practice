package Day23_TopologicalSortAndDAG;

import java.util.*;

/**
 * LeetCode 1136: Parallel Courses
 *
 * Complexity:
 * - Level-Order Kahn's BFS: O(V + E) time, O(V + E) space.
 * - DFS Longest Path Memoization: O(V + E) time, O(V + E) space.
 */
public class ParallelCourses {

    public static int minimumSemestersDFS(int n, int[][] relations) {
        if (n <= 0) return 0;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        if (relations != null) {
            for (int[] r : relations) adj.get(r[0]).add(r[1]);
        }
        int[] state = new int[n + 1];
        int[] depth = new int[n + 1];
        int maxSem = 0;
        for (int i = 1; i <= n; i++) {
            int len = dfsDepth(i, adj, state, depth);
            if (len == -1) return -1;
            maxSem = Math.max(maxSem, len);
        }
        return maxSem;
    }

    private static int dfsDepth(int u, List<List<Integer>> adj, int[] state, int[] depth) {
        if (state[u] == 1) return -1;
        if (state[u] == 2) return depth[u];
        state[u] = 1;
        int maxChild = 0;
        for (int v : adj.get(u)) {
            int d = dfsDepth(v, adj, state, depth);
            if (d == -1) return -1;
            maxChild = Math.max(maxChild, d);
        }
        state[u] = 2;
        depth[u] = 1 + maxChild;
        return depth[u];
    }

    public static int minimumSemestersBFS(int n, int[][] relations) {
        if (n <= 0) return 0;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        int[] indegree = new int[n + 1];
        if (relations != null) {
            for (int[] r : relations) {
                adj.get(r[0]).add(r[1]);
                indegree[r[1]]++;
            }
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            if (indegree[i] == 0) q.offer(i);
        }
        int semesters = 0, studied = 0;
        while (!q.isEmpty()) {
            semesters++;
            int sz = q.size();
            for (int i = 0; i < sz; i++) {
                int u = q.poll();
                studied++;
                for (int v : adj.get(u)) {
                    if (--indegree[v] == 0) q.offer(v);
                }
            }
        }
        return studied == n ? semesters : -1;
    }

    public static void main(String[] args) {
        assert minimumSemestersDFS(3, new int[][]{{1, 3}, {2, 3}}) == 2 : "DFS failed";
        assert minimumSemestersBFS(3, new int[][]{{1, 3}, {2, 3}}) == 2 : "BFS failed";
        assert minimumSemestersBFS(3, new int[][]{{1, 2}, {2, 3}}) == 3 : "Chain failed";
        assert minimumSemestersBFS(3, new int[][]{{1, 2}, {2, 3}, {3, 1}}) == -1 : "Cycle returns -1";
        assert minimumSemestersBFS(4, null) == 1 : "All independent";

        System.out.println("Execution completed successfully for ParallelCourses.");
    }
}
