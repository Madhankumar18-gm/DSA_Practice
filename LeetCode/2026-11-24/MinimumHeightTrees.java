package Day23_TopologicalSortAndDAG;

import java.util.*;

/**
 * LeetCode 310: Minimum Height Trees
 *
 * Complexity:
 * - Brute Force BFS Every Root: O(N^2) time.
 * - Topological Onion Leaf Peeling: O(N) time, O(N) space.
 */
public class MinimumHeightTrees {

    public static List<Integer> findMinHeightTreesNaive(int n, int[][] edges) {
        if (n == 1) return Collections.singletonList(0);
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int minH = Integer.MAX_VALUE;
        List<Integer> res = new ArrayList<>();
        for (int root = 0; root < n; root++) {
            int h = bfsHeight(root, n, adj);
            if (h < minH) {
                minH = h;
                res.clear();
                res.add(root);
            } else if (h == minH) {
                res.add(root);
            }
        }
        return res;
    }

    private static int bfsHeight(int start, int n, List<List<Integer>> adj) {
        boolean[] vis = new boolean[n];
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(start);
        vis[start] = true;
        int height = -1;
        while (!q.isEmpty()) {
            int sz = q.size();
            height++;
            for (int i = 0; i < sz; i++) {
                int u = q.poll();
                for (int v : adj.get(u)) {
                    if (!vis[v]) {
                        vis[v] = true;
                        q.offer(v);
                    }
                }
            }
        }
        return height;
    }

    public static List<Integer> findMinHeightTreesOptimal(int n, int[][] edges) {
        if (n <= 0) return Collections.emptyList();
        if (n == 1) return Collections.singletonList(0);
        List<Set<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new HashSet<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        Queue<Integer> leaves = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() == 1) leaves.offer(i);
        }
        int remaining = n;
        while (remaining > 2) {
            int sz = leaves.size();
            remaining -= sz;
            for (int i = 0; i < sz; i++) {
                int leaf = leaves.poll();
                int neighbor = adj.get(leaf).iterator().next();
                adj.get(neighbor).remove(leaf);
                if (adj.get(neighbor).size() == 1) leaves.offer(neighbor);
            }
        }
        return new ArrayList<>(leaves);
    }

    public static void main(String[] args) {
        int[][] e1 = {{1, 0}, {1, 2}, {1, 3}};
        assert Collections.singletonList(1).equals(findMinHeightTreesNaive(4, e1)) : "Naive failed";
        assert Collections.singletonList(1).equals(findMinHeightTreesOptimal(4, e1)) : "Optimal 4-node failed";
        int[][] e2 = {{3, 0}, {3, 1}, {3, 2}, {3, 4}, {5, 4}};
        List<Integer> r2 = findMinHeightTreesOptimal(6, e2);
        Collections.sort(r2);
        assert Arrays.asList(3, 4).equals(r2) : "2 centroids failed";
        assert Collections.singletonList(0).equals(findMinHeightTreesOptimal(1, new int[][]{})) : "Single node";
        assert findMinHeightTreesOptimal(0, new int[][]{}).isEmpty() : "Zero nodes";

        System.out.println("Execution completed successfully for MinimumHeightTrees.");
    }
}
