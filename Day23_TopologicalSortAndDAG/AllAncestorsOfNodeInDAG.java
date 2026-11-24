package Day23_TopologicalSortAndDAG;

import java.util.*;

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
}
