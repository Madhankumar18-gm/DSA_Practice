package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

/**
 * LeetCode 721: Accounts Merge
 *
 * Complexity:
 * - DFS Bipartite Email Graph: O(N * K log(N * K)) time.
 * - DSU Email Ownership Merging: O(N * K * alpha(N) + N * K log(N * K)) time, O(N * K) space.
 */
public class AccountsMerge {

    public static List<List<String>> accountsMergeDFS(List<List<String>> accounts) {
        Map<String, List<String>> graph = new HashMap<>();
        Map<String, String> emailToName = new HashMap<>();
        for (List<String> acc : accounts) {
            String name = acc.get(0);
            String first = acc.get(1);
            for (int i = 1; i < acc.size(); i++) {
                String email = acc.get(i);
                emailToName.put(email, name);
                graph.computeIfAbsent(first, k -> new ArrayList<>()).add(email);
                graph.computeIfAbsent(email, k -> new ArrayList<>()).add(first);
            }
        }
        Set<String> vis = new HashSet<>();
        List<List<String>> res = new ArrayList<>();
        for (String email : emailToName.keySet()) {
            if (vis.add(email)) {
                List<String> comp = new ArrayList<>();
                dfsCollect(email, graph, vis, comp);
                Collections.sort(comp);
                comp.add(0, emailToName.get(email));
                res.add(comp);
            }
        }
        return res;
    }

    private static void dfsCollect(String email, Map<String, List<String>> g, Set<String> vis, List<String> comp) {
        comp.add(email);
        for (String next : g.getOrDefault(email, Collections.emptyList())) {
            if (vis.add(next)) dfsCollect(next, g, vis, comp);
        }
    }

    public static List<List<String>> accountsMergeDSU(List<List<String>> accounts) {
        int n = accounts.size();
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        Map<String, Integer> emailOwner = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String email = accounts.get(i).get(j);
                Integer prev = emailOwner.putIfAbsent(email, i);
                if (prev != null) unionAcc(parent, i, prev);
            }
        }
        Map<Integer, TreeSet<String>> grouped = new HashMap<>();
        for (Map.Entry<String, Integer> e : emailOwner.entrySet()) {
            int root = findAcc(parent, e.getValue());
            grouped.computeIfAbsent(root, k -> new TreeSet<>()).add(e.getKey());
        }
        List<List<String>> res = new ArrayList<>();
        for (Map.Entry<Integer, TreeSet<String>> e : grouped.entrySet()) {
            List<String> list = new ArrayList<>();
            list.add(accounts.get(e.getKey()).get(0));
            list.addAll(e.getValue());
            res.add(list);
        }
        return res;
    }

    private static int findAcc(int[] p, int i) {
        if (p[i] != i) p[i] = findAcc(p, p[i]);
        return p[i];
    }

    private static void unionAcc(int[] p, int a, int b) {
        int ra = findAcc(p, a), rb = findAcc(p, b);
        if (ra != rb) p[ra] = rb;
    }

    public static void main(String[] args) {
        List<List<String>> acc = Arrays.asList(
            Arrays.asList("John", "johnsmith@mail.com", "john_newyork@mail.com"),
            Arrays.asList("John", "johnsmith@mail.com", "john00@mail.com"),
            Arrays.asList("Mary", "mary@mail.com"),
            Arrays.asList("John", "johnnybravo@mail.com")
        );
        assert accountsMergeDFS(acc).size() == 3 : "DFS should merge into 3 accounts";
        List<List<String>> dsuRes = accountsMergeDSU(acc);
        assert dsuRes.size() == 3 : "DSU should merge into 3 accounts";
        assert accountsMergeDSU(Collections.emptyList()).isEmpty() : "Empty input";

        System.out.println("Execution completed successfully for AccountsMerge.");
    }
}
