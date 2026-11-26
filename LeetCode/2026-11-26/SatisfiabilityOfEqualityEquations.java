package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

/**
 * LeetCode 990: Satisfiability of Equality Equations
 *
 * Complexity:
 * - Graph DFS Component Coloring: O(N + 26) time.
 * - 26-Variable Disjoint Set Union: O(N * alpha(26)) = O(N) time, O(1) space.
 */
public class SatisfiabilityOfEqualityEquations {

    public static boolean equationsPossibleDFS(String[] equations) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 26; i++) adj.add(new ArrayList<>());
        for (String eq : equations) {
            if (eq.charAt(1) == '=') {
                int u = eq.charAt(0) - 'a', v = eq.charAt(3) - 'a';
                adj.get(u).add(v);
                adj.get(v).add(u);
            }
        }
        int[] color = new int[26];
        int c = 1;
        for (int i = 0; i < 26; i++) {
            if (color[i] == 0) colorComponent(i, c++, adj, color);
        }
        for (String eq : equations) {
            if (eq.charAt(1) == '!') {
                if (color[eq.charAt(0) - 'a'] == color[eq.charAt(3) - 'a']) return false;
            }
        }
        return true;
    }

    private static void colorComponent(int u, int c, List<List<Integer>> adj, int[] color) {
        color[u] = c;
        for (int v : adj.get(u)) {
            if (color[v] == 0) colorComponent(v, c, adj, color);
        }
    }

    public static boolean equationsPossibleDSU(String[] equations) {
        int[] parent = new int[26];
        for (int i = 0; i < 26; i++) parent[i] = i;
        for (String eq : equations) {
            if (eq.charAt(1) == '=') {
                int ra = findVar(parent, eq.charAt(0) - 'a');
                int rb = findVar(parent, eq.charAt(3) - 'a');
                parent[ra] = rb;
            }
        }
        for (String eq : equations) {
            if (eq.charAt(1) == '!') {
                if (findVar(parent, eq.charAt(0) - 'a') == findVar(parent, eq.charAt(3) - 'a')) return false;
            }
        }
        return true;
    }

    private static int findVar(int[] p, int x) {
        if (p[x] != x) p[x] = findVar(p, p[x]);
        return p[x];
    }

    public static void main(String[] args) {
        assert !equationsPossibleDFS(new String[]{"a==b", "b!=a"}) : "Contradiction failed";
        assert equationsPossibleDSU(new String[]{"b==a", "a==b"}) : "Consistent failed";
        assert !equationsPossibleDSU(new String[]{"a==b", "b==c", "a!=c"}) : "Transitive contradiction";
        assert !equationsPossibleDSU(new String[]{"a!=a"}) : "Self inequality false";
        assert equationsPossibleDSU(new String[]{"c==c"}) : "Self equality true";

        System.out.println("Execution completed successfully for SatisfiabilityOfEqualityEquations.");
    }
}
