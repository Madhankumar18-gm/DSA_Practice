package Day23_TopologicalSortAndDAG;

import java.util.*;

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

    public static void main(String[] args) {
        int[][] richer = {{1, 0}, {2, 1}, {3, 1}, {3, 7}, {4, 3}, {5, 3}, {6, 3}};
        int[] quiet = {3, 2, 5, 4, 6, 1, 7, 0};
        int[] expected = {5, 5, 2, 5, 4, 5, 6, 7};
        assert Arrays.equals(loudAndRichDFS(richer, quiet), expected) : "DFS failed";
    }
}
