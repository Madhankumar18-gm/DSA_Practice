package Day23_TopologicalSortAndDAG;

import java.util.*;

/**
 * LeetCode 269: Alien Dictionary
 *
 * Complexity:
 * - DFS Topological Sort: O(C) where C is total characters across all words.
 * - Kahn's BFS: O(C) time, O(1) space (26 alphabet characters).
 */
public class AlienDictionary {

    public static String alienOrderDFS(String[] words) {
        if (words == null || words.length == 0) return "";
        Map<Character, Set<Character>> adj = new HashMap<>();
        for (String w : words) {
            for (char c : w.toCharArray()) adj.putIfAbsent(c, new HashSet<>());
        }
        for (int i = 0; i < words.length - 1; i++) {
            String w1 = words[i], w2 = words[i + 1];
            if (w1.length() > w2.length() && w1.startsWith(w2)) return "";
            int len = Math.min(w1.length(), w2.length());
            for (int j = 0; j < len; j++) {
                if (w1.charAt(j) != w2.charAt(j)) {
                    adj.get(w1.charAt(j)).add(w2.charAt(j));
                    break;
                }
            }
        }
        Map<Character, Integer> state = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        for (char c : adj.keySet()) {
            if (state.getOrDefault(c, 0) == 0 && dfsCycle(c, adj, state, sb)) return "";
        }
        return sb.reverse().toString();
    }

    private static boolean dfsCycle(char u, Map<Character, Set<Character>> adj, Map<Character, Integer> state, StringBuilder sb) {
        state.put(u, 1);
        for (char v : adj.get(u)) {
            int st = state.getOrDefault(v, 0);
            if (st == 1) return true;
            if (st == 0 && dfsCycle(v, adj, state, sb)) return true;
        }
        state.put(u, 2);
        sb.append(u);
        return false;
    }

    public static String alienOrderKahn(String[] words) {
        if (words == null || words.length == 0) return "";
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> indegree = new HashMap<>();
        for (String w : words) {
            for (char c : w.toCharArray()) {
                adj.putIfAbsent(c, new HashSet<>());
                indegree.putIfAbsent(c, 0);
            }
        }
        for (int i = 0; i < words.length - 1; i++) {
            String w1 = words[i], w2 = words[i + 1];
            if (w1.length() > w2.length() && w1.startsWith(w2)) return "";
            int len = Math.min(w1.length(), w2.length());
            for (int j = 0; j < len; j++) {
                char c1 = w1.charAt(j), c2 = w2.charAt(j);
                if (c1 != c2) {
                    if (adj.get(c1).add(c2)) {
                        indegree.put(c2, indegree.get(c2) + 1);
                    }
                    break;
                }
            }
        }
        Queue<Character> q = new ArrayDeque<>();
        for (Map.Entry<Character, Integer> e : indegree.entrySet()) {
            if (e.getValue() == 0) q.offer(e.getKey());
        }
        StringBuilder sb = new StringBuilder();
        while (!q.isEmpty()) {
            char u = q.poll();
            sb.append(u);
            for (char v : adj.get(u)) {
                indegree.put(v, indegree.get(v) - 1);
                if (indegree.get(v) == 0) q.offer(v);
            }
        }
        return sb.length() == indegree.size() ? sb.toString() : "";
    }

    public static void main(String[] args) {
        String[] w1 = {"wrt", "wrf", "er", "ett", "rftt"};
        assert "wertf".equals(alienOrderDFS(w1)) : "DFS failed";
        assert "wertf".equals(alienOrderKahn(w1)) : "Kahn failed";
        assert "zx".equals(alienOrderKahn(new String[]{"z", "x"})) : "2 words failed";
        assert "".equals(alienOrderKahn(new String[]{"z", "x", "z"})) : "Cycle invalid";
        assert "".equals(alienOrderKahn(new String[]{"abc", "ab"})) : "Prefix invalid";

        System.out.println("Execution completed successfully for AlienDictionary.");
    }
}
