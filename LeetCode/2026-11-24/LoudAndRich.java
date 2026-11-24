package Day23_TopologicalSortAndDAG;

import java.util.*;

/**
 * LeetCode 851: Loud and Rich
 *
 * Complexity:
 * - DFS Memoization: O(N + E) time, O(N + E) space.
 * - Kahn's BFS Propagation: O(N + E) time, O(N + E) space.
 */
public class LoudAndRich {

    public static int[] loudAndRichDFS(int[][] richer, int[] quiet) {
        int n = quiet.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] r : richer) adj.get(r[1]).add(r[0]); // u -> richer nodes
        int[] ans = new int[n];
        Arrays.fill(ans, -1);
        for (int i = 0; i < n; i++) dfs(i, adj, quiet, ans);
        return ans;
    }

    private static int dfs(int u, List<List<Integer>> adj, int[] quiet, int[] ans) {
        if (ans[u] != -1) return ans[u];
        int best = u;
        for (int v : adj.get(u)) {
            int cand = dfs(v, adj, quiet, ans);
            if (quiet[cand] < quiet[best]) best = cand;
        }
        ans[u] = best;
        return best;
    }

    public static int[] loudAndRichKahn(int[][] richer, int[] quiet) {
        int n = quiet.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[] indegree = new int[n];
        for (int[] r : richer) {
            adj.get(r[0]).add(r[1]); // richer -> poorer
            indegree[r[1]]++;
        }
        int[] ans = new int[n];
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            ans[i] = i;
            if (indegree[i] == 0) q.offer(i);
        }
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj.get(u)) {
                if (quiet[ans[u]] < quiet[ans[v]]) ans[v] = ans[u];
                if (--indegree[v] == 0) q.offer(v);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[][] richer = {{1, 0}, {2, 1}, {3, 1}, {3, 7}, {4, 3}, {5, 3}, {6, 3}};
        int[] quiet = {3, 2, 5, 4, 6, 1, 7, 0};
        int[] expected = {5, 5, 2, 5, 4, 5, 6, 7};
        assert Arrays.equals(loudAndRichDFS(richer, quiet), expected) : "DFS failed";
        assert Arrays.equals(loudAndRichKahn(richer, quiet), expected) : "Kahn failed";
        assert Arrays.equals(loudAndRichKahn(new int[][]{}, new int[]{0}), new int[]{0}) : "Single person";

        System.out.println("Execution completed successfully for LoudAndRich.");
    }
}
