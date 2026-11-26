package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

/**
 * LeetCode 1202: Smallest String With Swaps
 *
 * Complexity:
 * - DSU + PriorityQueue / Bucket Sort per Component: O(N log N) time, O(N) space.
 */
public class SmallestStringWithSwaps {

    public static String smallestStringDFS(String s, List<List<Integer>> pairs) {
        if (s == null || pairs == null) return s;
        int n = s.length();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> p : pairs) {
            adj.get(p.get(0)).add(p.get(1));
            adj.get(p.get(1)).add(p.get(0));
        }
        boolean[] vis = new boolean[n];
        char[] res = s.toCharArray();
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();
                dfsComp(i, s, adj, vis, indices, chars);
                Collections.sort(indices);
                Collections.sort(chars);
                for (int k = 0; k < indices.size(); k++) res[indices.get(k)] = chars.get(k);
            }
        }
        return new String(res);
    }

    private static void dfsComp(int u, String s, List<List<Integer>> adj, boolean[] vis, List<Integer> idx, List<Character> ch) {
        vis[u] = true;
        idx.add(u);
        ch.add(s.charAt(u));
        for (int v : adj.get(u)) {
            if (!vis[v]) dfsComp(v, s, adj, vis, idx, ch);
        }
    }

    public static String smallestStringDSU(String s, List<List<Integer>> pairs) {
        if (s == null || pairs == null) return s;
        int n = s.length();
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (List<Integer> p : pairs) {
            int ru = findIdx(parent, p.get(0)), rv = findIdx(parent, p.get(1));
            if (ru != rv) parent[ru] = rv;
        }
        Map<Integer, PriorityQueue<Character>> comps = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = findIdx(parent, i);
            comps.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }
        char[] res = new char[n];
        for (int i = 0; i < n; i++) {
            res[i] = comps.get(findIdx(parent, i)).poll();
        }
        return new String(res);
    }

    private static int findIdx(int[] p, int i) {
        if (p[i] != i) p[i] = findIdx(p, p[i]);
        return p[i];
    }

    public static void main(String[] args) {
        List<List<Integer>> p1 = Arrays.asList(Arrays.asList(0, 3), Arrays.asList(1, 2));
        assert "bacd".equals(smallestStringDFS("dcab", p1)) : "DFS failed";
        assert "bacd".equals(smallestStringDSU("dcab", p1)) : "DSU failed";
        List<List<Integer>> p2 = Arrays.asList(Arrays.asList(0, 3), Arrays.asList(1, 2), Arrays.asList(0, 2));
        assert "abcd".equals(smallestStringDSU("dcab", p2)) : "Full connected failed";
        assert "cba".equals(smallestStringDSU("cba", Collections.emptyList())) : "No swaps";

        System.out.println("Execution completed successfully for SmallestStringWithSwaps.");
    }
}
