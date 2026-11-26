package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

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

    public static void main(String[] args) {
        List<List<Integer>> p1 = Arrays.asList(Arrays.asList(0, 3), Arrays.asList(1, 2));
        assert "bacd".equals(smallestStringDFS("dcab", p1)) : "DFS failed";
    }
}
