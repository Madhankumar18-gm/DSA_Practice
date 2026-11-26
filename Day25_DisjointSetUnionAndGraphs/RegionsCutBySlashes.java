package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

public class RegionsCutBySlashes {

    public static int regionsBySlashesUpscaleDFS(String[] grid) {
        int n = grid.length;
        int[][] g = new int[n * 3][n * 3];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                char ch = grid[r].charAt(c);
                if (ch == '/') {
                    g[r * 3][c * 3 + 2] = 1;
                    g[r * 3 + 1][c * 3 + 1] = 1;
                    g[r * 3 + 2][c * 3] = 1;
                } else if (ch == '\\') {
                    g[r * 3][c * 3] = 1;
                    g[r * 3 + 1][c * 3 + 1] = 1;
                    g[r * 3 + 2][c * 3 + 2] = 1;
                }
            }
        }
        int regions = 0;
        for (int r = 0; r < n * 3; r++) {
            for (int c = 0; c < n * 3; c++) {
                if (g[r][c] == 0) {
                    regions++;
                    floodFill(g, r, c);
                }
            }
        }
        return regions;
    }

    private static void floodFill(int[][] g, int r, int c) {
        if (r < 0 || r >= g.length || c < 0 || c >= g.length || g[r][c] != 0) return;
        g[r][c] = 1;
        floodFill(g, r + 1, c);
        floodFill(g, r - 1, c);
        floodFill(g, r, c + 1);
        floodFill(g, r, c - 1);
    }

    public static void main(String[] args) {
        assert regionsBySlashesUpscaleDFS(new String[]{" /", "/ "}) == 2 : "DFS failed";
    }
}
