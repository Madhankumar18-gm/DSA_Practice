package Day24_ShortestPathsAndMST;

import java.util.*;

/**
 * LeetCode 1631: Path With Minimum Effort
 *
 * Complexity:
 * - Binary Search + BFS: O(M * N * log(MaxHeight)) time.
 * - Dijkstra's Min-Max PriorityQueue: O(M * N * log(M * N)) time, O(M * N) space.
 */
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

    public static int minimumEffortDijkstra(int[][] heights) {
        if (heights == null || heights.length == 0) return 0;
        int m = heights.length, n = heights[0].length;
        int[][] dist = new int[m][n];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        dist[0][0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[]{0, 0, 0});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int eff = cur[0], r = cur[1], c = cur[2];
            if (eff > dist[r][c]) continue;
            if (r == m - 1 && c == n - 1) return eff;
            for (int[] d : DIRS) {
                int nr = r + d[0], nc = c + d[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                    int nextEff = Math.max(eff, Math.abs(heights[nr][nc] - heights[r][c]));
                    if (nextEff < dist[nr][nc]) {
                        dist[nr][nc] = nextEff;
                        pq.offer(new int[]{nextEff, nr, nc});
                    }
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int[][] h1 = {{1, 2, 2}, {3, 8, 2}, {5, 3, 5}};
        assert minimumEffortBinarySearch(h1) == 2 : "Binary search failed";
        assert minimumEffortDijkstra(h1) == 2 : "Dijkstra failed";
        int[][] h2 = {{1, 2, 1, 1, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 1, 1, 2, 1}};
        assert minimumEffortDijkstra(h2) == 0 : "Zero effort path failed";
        assert minimumEffortDijkstra(new int[][]{{7}}) == 0 : "1x1 grid";
        assert minimumEffortDijkstra(null) == 0 : "Null grid";

        System.out.println("Execution completed successfully for PathWithMinimumEffort.");
    }
}
