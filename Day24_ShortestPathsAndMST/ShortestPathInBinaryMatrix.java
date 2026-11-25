package Day24_ShortestPathsAndMST;

import java.util.*;

/**
 * LeetCode 1091: Shortest Path in Binary Matrix
 *
 * Complexity:
 * - Standard 8-Directional BFS: O(N^2) time, O(N^2) space.
 * - A* Chebyshev Heuristic Search: Faster practical exploration on open grids.
 */
public class ShortestPathInBinaryMatrix {

    private static final int[][] DIRS8 = {
        {-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}
    };

    public static int shortestPathBinaryMatrixBFS(int[][] grid) {
        if (grid == null || grid.length == 0) return -1;
        int n = grid.length;
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) return -1;
        boolean[][] vis = new boolean[n][n];
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0, 1});
        vis[0][0] = true;
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            if (cur[0] == n - 1 && cur[1] == n - 1) return cur[2];
            for (int[] d : DIRS8) {
                int nr = cur[0] + d[0], nc = cur[1] + d[1];
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && !vis[nr][nc] && grid[nr][nc] == 0) {
                    vis[nr][nc] = true;
                    q.offer(new int[]{nr, nc, cur[2] + 1});
                }
            }
        }
        return -1;
    }

    public static int shortestPathBinaryMatrixAStar(int[][] grid) {
        if (grid == null || grid.length == 0) return -1;
        int n = grid.length;
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) return -1;
        int[][] bestDist = new int[n][n];
        for (int[] row : bestDist) Arrays.fill(row, Integer.MAX_VALUE);
        bestDist[0][0] = 1;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[3], b[3]));
        pq.offer(new int[]{0, 0, 1, 1 + Math.max(n - 1, n - 1)});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int r = cur[0], c = cur[1], dist = cur[2];
            if (r == n - 1 && c == n - 1) return dist;
            if (dist > bestDist[r][c]) continue;
            for (int[] d : DIRS8) {
                int nr = r + d[0], nc = c + d[1];
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0) {
                    int nd = dist + 1;
                    if (nd < bestDist[nr][nc]) {
                        bestDist[nr][nc] = nd;
                        int h = Math.max(n - 1 - nr, n - 1 - nc);
                        pq.offer(new int[]{nr, nc, nd, nd + h});
                    }
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] g1 = {{0, 1}, {1, 0}};
        assert shortestPathBinaryMatrixBFS(g1) == 2 : "BFS 2x2 failed";
        assert shortestPathBinaryMatrixAStar(g1) == 2 : "A* 2x2 failed";
        int[][] g2 = {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}};
        assert shortestPathBinaryMatrixAStar(g2) == 4 : "A* 3x3 failed";
        assert shortestPathBinaryMatrixAStar(new int[][]{{1, 0}, {0, 0}}) == -1 : "Blocked start";
        assert shortestPathBinaryMatrixAStar(new int[][]{{0}}) == 1 : "Single clear cell";

        System.out.println("Execution completed successfully for ShortestPathInBinaryMatrix.");
    }
}
