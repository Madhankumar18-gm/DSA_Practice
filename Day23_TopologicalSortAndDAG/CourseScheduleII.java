package Day23_TopologicalSortAndDAG;

import java.util.*;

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

    public static void main(String[] args) {
        int[] o1 = findOrderDFS(2, new int[][]{{1, 0}});
        assert Arrays.equals(o1, new int[]{0, 1}) : "DFS basic failed";
    }
}
