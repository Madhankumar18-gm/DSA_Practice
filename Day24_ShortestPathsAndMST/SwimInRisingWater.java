package Day24_ShortestPathsAndMST;

import java.util.*;

public class SwimInRisingWater {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public static int swimInWaterBinarySearch(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int n = grid.length;
        int left = Math.max(grid[0][0], grid[n - 1][n - 1]), right = n * n - 1, ans = right;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (canSwim(grid, 0, 0, mid, new boolean[n][n])) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }

    private static boolean canSwim(int[][] g, int r, int c, int t, boolean[][] vis) {
        int n = g.length;
        if (r < 0 || r >= n || c < 0 || c >= n || vis[r][c] || g[r][c] > t) return false;
        if (r == n - 1 && c == n - 1) return true;
        vis[r][c] = true;
        for (int[] d : DIRS) {
            if (canSwim(g, r + d[0], c + d[1], t, vis)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] g1 = {{0, 2}, {1, 3}};
        assert swimInWaterBinarySearch(g1) == 3 : "Binary search failed";
    }
}
