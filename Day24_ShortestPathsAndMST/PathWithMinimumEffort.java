package Day24_ShortestPathsAndMST;

import java.util.*;

public class PathWithMinimumEffort {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public static int minimumEffortBinarySearch(int[][] heights) {
        if (heights == null || heights.length == 0) return 0;
        int left = 0, right = 1_000_000, ans = right;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (canReach(heights, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }

    private static boolean canReach(int[][] h, int limit) {
        int m = h.length, n = h[0].length;
        boolean[][] vis = new boolean[m][n];
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0});
        vis[0][0] = true;
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            if (cur[0] == m - 1 && cur[1] == n - 1) return true;
            for (int[] d : DIRS) {
                int nr = cur[0] + d[0], nc = cur[1] + d[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && !vis[nr][nc]) {
                    if (Math.abs(h[nr][nc] - h[cur[0]][cur[1]]) <= limit) {
                        vis[nr][nc] = true;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] h1 = {{1, 2, 2}, {3, 8, 2}, {5, 3, 5}};
        assert minimumEffortBinarySearch(h1) == 2 : "Binary search failed";
    }
}
