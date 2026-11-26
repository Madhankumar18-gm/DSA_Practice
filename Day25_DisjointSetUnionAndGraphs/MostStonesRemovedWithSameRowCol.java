package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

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

    public static void main(String[] args) {
        int[][] s1 = {{0,0},{0,1},{1,0},{1,2},{2,1},{2,2}};
        assert removeStonesDFS(s1) == 5 : "DFS failed";
    }
}
