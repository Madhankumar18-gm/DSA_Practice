package Day24_ShortestPathsAndMST;

import java.util.*;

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

    public static void main(String[] args) {
        int[][] g1 = {{0, 1}, {1, 0}};
        assert shortestPathBinaryMatrixBFS(g1) == 2 : "BFS 2x2 failed";
    }
}
