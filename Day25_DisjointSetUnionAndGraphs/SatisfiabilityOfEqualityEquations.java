package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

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

    public static void main(String[] args) {
        assert !equationsPossibleDFS(new String[]{"a==b", "b!=a"}) : "Contradiction failed";
    }
}
