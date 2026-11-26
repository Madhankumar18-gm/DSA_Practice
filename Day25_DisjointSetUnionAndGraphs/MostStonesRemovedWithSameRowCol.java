package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

/**
 * LeetCode 947: Most Stones Removed with Same Row or Column
 *
 * Complexity:
 * - Stone DFS Component Counting: O(N^2) time.
 * - Coordinate Offset DSU (row and col + 10001): O(N * alpha(N)) time, O(N) space.
 */
public class MostStonesRemovedWithSameRowCol {

    public static int removeStonesDFS(int[][] stones) {
        if (stones == null || stones.length == 0) return 0;
        int n = stones.length;
        boolean[] vis = new boolean[n];
        int comps = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                comps++;
                dfsStone(i, stones, vis);
            }
        }
        return n - comps;
    }

    private static void dfsStone(int i, int[][] stones, boolean[] vis) {
        vis[i] = true;
        for (int j = 0; j < stones.length; j++) {
            if (!vis[j] && (stones[i][0] == stones[j][0] || stones[i][1] == stones[j][1])) {
                dfsStone(j, stones, vis);
            }
        }
    }

    public static int removeStonesDSU(int[][] stones) {
        if (stones == null || stones.length == 0) return 0;
        Map<Integer, Integer> parent = new HashMap<>();
        for (int[] s : stones) {
            unionRC(parent, s[0], s[1] + 10001);
        }
        Set<Integer> roots = new HashSet<>();
        for (int[] s : stones) {
            roots.add(findRC(parent, s[0]));
        }
        return stones.length - roots.size();
    }

    private static int findRC(Map<Integer, Integer> p, int x) {
        p.putIfAbsent(x, x);
        if (p.get(x) != x) p.put(x, findRC(p, p.get(x)));
        return p.get(x);
    }

    private static void unionRC(Map<Integer, Integer> p, int a, int b) {
        int ra = findRC(p, a), rb = findRC(p, b);
        if (ra != rb) p.put(ra, rb);
    }

    public static void main(String[] args) {
        int[][] s1 = {{0,0},{0,1},{1,0},{1,2},{2,1},{2,2}};
        assert removeStonesDFS(s1) == 5 : "DFS failed";
        assert removeStonesDSU(s1) == 5 : "DSU failed";
        int[][] s2 = {{0,0},{0,2},{1,1},{2,0},{2,2}};
        assert removeStonesDSU(s2) == 3 : "5 stones 2 components";
        assert removeStonesDSU(new int[][]{{0, 0}}) == 0 : "Single stone";
        assert removeStonesDSU(null) == 0 : "Null stones";

        System.out.println("Execution completed successfully for MostStonesRemovedWithSameRowCol.");
    }
}
