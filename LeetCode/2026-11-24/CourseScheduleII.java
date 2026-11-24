package Day23_TopologicalSortAndDAG;

import java.util.*;

/**
 * LeetCode 210: Course Schedule II
 *
 * Complexity:
 * - DFS Post-Order: O(V + E) time, O(V + E) space.
 * - Kahn's In-Degree BFS: O(V + E) time, O(V + E) space.
 */
public class CourseScheduleII {

    public static int[] findOrderDFS(int numCourses, int[][] prerequisites) {
        if (numCourses <= 0) return new int[0];
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        if (prerequisites != null) {
            for (int[] p : prerequisites) adj.get(p[1]).add(p[0]);
        }
        int[] state = new int[numCourses];
        List<Integer> post = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0 && hasCycleDFS(i, adj, state, post)) return new int[0];
        }
        Collections.reverse(post);
        int[] res = new int[numCourses];
        for (int i = 0; i < numCourses; i++) res[i] = post.get(i);
        return res;
    }

    private static boolean hasCycleDFS(int u, List<List<Integer>> adj, int[] state, List<Integer> post) {
        state[u] = 1;
        for (int v : adj.get(u)) {
            if (state[v] == 1) return true;
            if (state[v] == 0 && hasCycleDFS(v, adj, state, post)) return true;
        }
        state[u] = 2;
        post.add(u);
        return false;
    }

    public static int[] findOrderKahn(int numCourses, int[][] prerequisites) {
        if (numCourses <= 0) return new int[0];
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        int[] indegree = new int[numCourses];
        if (prerequisites != null) {
            for (int[] p : prerequisites) {
                adj.get(p[1]).add(p[0]);
                indegree[p[0]]++;
            }
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) q.offer(i);
        }
        int[] order = new int[numCourses];
        int idx = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            order[idx++] = u;
            for (int v : adj.get(u)) {
                if (--indegree[v] == 0) q.offer(v);
            }
        }
        return idx == numCourses ? order : new int[0];
    }

    public static void main(String[] args) {
        int[] o1 = findOrderDFS(2, new int[][]{{1, 0}});
        assert Arrays.equals(o1, new int[]{0, 1}) : "DFS basic failed";
        int[] o2 = findOrderKahn(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}});
        assert o2.length == 4 && o2[0] == 0 && o2[3] == 3 : "Kahn 4-course failed";
        assert findOrderKahn(2, new int[][]{{1, 0}, {0, 1}}).length == 0 : "Cycle returns empty";
        assert findOrderKahn(1, new int[][]{}).length == 1 : "Single course";

        System.out.println("Execution completed successfully for CourseScheduleII.");
    }
}
