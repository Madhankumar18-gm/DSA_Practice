package Day23_TopologicalSortAndDAG;

import java.util.*;

/**
 * LeetCode 329: Longest Increasing Path in a Matrix
 *
 * Complexity:
 * - DFS + Memoization on Implicit DAG: O(M * N) time, O(M * N) space.
 * - Kahn's Out-Degree Peeling BFS: O(M * N) time, O(M * N) space.
 */
public class LongestIncreasingPathInMatrix {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public static int longestIncreasingPathDFS(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        int m = matrix.length, n = matrix[0].length, best = 0;
        int[][] memo = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                best = Math.max(best, dfs(matrix, r, c, memo));
            }
        }
        return best;
    }

    private static int dfs(int[][] mat, int r, int c, int[][] memo) {
        if (memo[r][c] != 0) return memo[r][c];
        int max = 1;
        for (int[] d : DIRS) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nr < mat.length && nc >= 0 && nc < mat[0].length && mat[nr][nc] > mat[r][c]) {
                max = Math.max(max, 1 + dfs(mat, nr, nc, memo));
            }
        }
        memo[r][c] = max;
        return max;
    }

    public static int longestIncreasingPathKahn(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        int m = matrix.length, n = matrix[0].length;
        int[][] outdegree = new int[m][n];
        Queue<int[]> q = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                for (int[] d : DIRS) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && matrix[nr][nc] > matrix[r][c]) {
                        outdegree[r][c]++;
                    }
                }
                if (outdegree[r][c] == 0) q.offer(new int[]{r, c});
            }
        }
        int levels = 0;
        while (!q.isEmpty()) {
            levels++;
            int sz = q.size();
            for (int i = 0; i < sz; i++) {
                int[] cur = q.poll();
                for (int[] d : DIRS) {
                    int pr = cur[0] + d[0], pc = cur[1] + d[1];
                    if (pr >= 0 && pr < m && pc >= 0 && pc < n && matrix[pr][pc] < matrix[cur[0]][cur[1]]) {
                        if (--outdegree[pr][pc] == 0) q.offer(new int[]{pr, pc});
                    }
                }
            }
        }
        return levels;
    }

    public static void main(String[] args) {
        int[][] m1 = {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}};
        assert longestIncreasingPathDFS(m1) == 4 : "DFS failed";
        assert longestIncreasingPathKahn(m1) == 4 : "Kahn failed";
        int[][] m2 = {{3, 4, 5}, {3, 2, 6}, {2, 2, 1}};
        assert longestIncreasingPathKahn(m2) == 4 : "m2 failed";
        assert longestIncreasingPathKahn(new int[][]{{1}}) == 1 : "Single cell";
        assert longestIncreasingPathKahn(null) == 0 : "Null grid";

        System.out.println("Execution completed successfully for LongestIncreasingPathInMatrix.");
    }
}
