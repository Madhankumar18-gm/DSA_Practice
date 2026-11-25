package Day24_ShortestPathsAndMST;

import java.util.*;

/**
 * LeetCode 778: Swim in Rising Water
 *
 * Complexity:
 * - Binary Search + DFS: O(N^2 log N) time, O(N^2) space.
 * - Min-Heap Dijkstra: O(N^2 log N) time, O(N^2) space.
 */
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

    public static int swimInWaterDijkstra(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int n = grid.length;
        boolean[][] vis = new boolean[n][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[]{grid[0][0], 0, 0});
        vis[0][0] = true;
        int maxTime = 0;
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            maxTime = Math.max(maxTime, cur[0]);
            int r = cur[1], c = cur[2];
            if (r == n - 1 && c == n - 1) return maxTime;
            for (int[] d : DIRS) {
                int nr = r + d[0], nc = c + d[1];
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && !vis[nr][nc]) {
                    vis[nr][nc] = true;
                    pq.offer(new int[]{grid[nr][nc], nr, nc});
                }
            }
        }
        return maxTime;
    }

    public static void main(String[] args) {
        int[][] g1 = {{0, 2}, {1, 3}};
        assert swimInWaterBinarySearch(g1) == 3 : "Binary search failed";
        assert swimInWaterDijkstra(g1) == 3 : "Dijkstra 2x2 failed";
        int[][] g2 = {{0,1,2,3,4},{24,23,22,21,5},{12,13,14,15,16},{11,17,18,19,20},{10,9,8,7,6}};
        assert swimInWaterDijkstra(g2) == 16 : "Snake grid failed";
        assert swimInWaterDijkstra(new int[][]{{0}}) == 0 : "1x1 grid";
        assert swimInWaterDijkstra(null) == 0 : "Null grid";

        System.out.println("Execution completed successfully for SwimInRisingWater.");
    }
}
