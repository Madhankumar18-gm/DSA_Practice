package Day23_TopologicalSortAndDAG;

import java.util.*;

/**
 * LeetCode 2192: All Ancestors of a Node in a Directed Acyclic Graph
 *
 * Complexity:
 * - Topological Sort + TreeSet Propagation: O(V * E + V^2 log V) time.
 * - Sorted Source DFS Propagation: O(V * (V + E)) time, O(V + E) auxiliary space.
 */
public class AllAncestorsOfNodeInDAG {

    public static List<List<Integer>> getAncestorsTopo(int n, int[][] edges) {
        List<Set<Integer>> sets = new ArrayList<>();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            sets.add(new TreeSet<>());
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[n];
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            indegree[e[1]]++;
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.offer(i);
        }
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj.get(u)) {
                sets.get(v).add(u);
                sets.get(v).addAll(sets.get(u));
                if (--indegree[v] == 0) q.offer(v);
            }
        }
        List<List<Integer>> res = new ArrayList<>();
        for (Set<Integer> s : sets) res.add(new ArrayList<>(s));
        return res;
    }

    public static List<List<Integer>> getAncestorsDFS(int n, int[][] edges) {
        List<List<Integer>> res = new ArrayList<>();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            res.add(new ArrayList<>());
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) adj.get(e[0]).add(e[1]);
        for (int ancestor = 0; ancestor < n; ancestor++) {
            dfsMark(ancestor, ancestor, adj, res, new boolean[n]);
        }
        return res;
    }

    private static void dfsMark(int ancestor, int curr, List<List<Integer>> adj, List<List<Integer>> res, boolean[] vis) {
        vis[curr] = true;
        for (int next : adj.get(curr)) {
            if (!vis[next]) {
                res.get(next).add(ancestor);
                dfsMark(ancestor, next, adj, res, vis);
            }
        }
    }

    public static void main(String[] args) {
        int[][] e1 = {{0, 3}, {0, 4}, {1, 3}, {2, 4}, {2, 7}, {3, 5}, {3, 6}, {3, 7}, {4, 6}};
        List<List<Integer>> a1 = getAncestorsTopo(8, e1);
        assert a1.get(6).equals(Arrays.asList(0, 1, 2, 3, 4)) : "Node 6 ancestors failed";
        List<List<Integer>> a2 = getAncestorsDFS(8, e1);
        assert a1.equals(a2) : "DFS and Topo mismatch";
        List<List<Integer>> isolated = getAncestorsDFS(3, new int[][]{});
        assert isolated.get(0).isEmpty() && isolated.get(2).isEmpty() : "Isolated nodes";

        System.out.println("Execution completed successfully for AllAncestorsOfNodeInDAG.");
    }
}
