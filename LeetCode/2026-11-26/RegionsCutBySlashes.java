package Day25_DisjointSetUnionAndGraphs;

import java.util.*;

/**
 * LeetCode 959: Regions Cut By Slashes
 *
 * Complexity:
 * - 3x3 Upscaled Pixel Grid DFS: O(9 * N^2) time and space.
 * - 4-Triangle Cell Split DSU: O(N^2 * alpha(N)) time, O(N^2) space.
 */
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

    public static int regionsBySlashesDSU(String[] grid) {
        int n = grid.length;
        int total = 4 * n * n;
        int[] parent = new int[total];
        for (int i = 0; i < total; i++) parent[i] = i;
        int[] comps = {total};
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int base = 4 * (r * n + c);
                char ch = grid[r].charAt(c);
                if (ch != '/') {
                    unionReg(parent, base + 0, base + 1, comps);
                    unionReg(parent, base + 2, base + 3, comps);
                }
                if (ch != '\\') {
                    unionReg(parent, base + 0, base + 3, comps);
                    unionReg(parent, base + 1, base + 2, comps);
                }
                if (r + 1 < n) unionReg(parent, base + 2, 4 * ((r + 1) * n + c) + 0, comps);
                if (c + 1 < n) unionReg(parent, base + 1, 4 * (r * n + c + 1) + 3, comps);
            }
        }
        return comps[0];
    }

    private static int findReg(int[] p, int i) {
        if (p[i] != i) p[i] = findReg(p, p[i]);
        return p[i];
    }

    private static void unionReg(int[] p, int a, int b, int[] comps) {
        int ra = findReg(p, a), rb = findReg(p, b);
        if (ra != rb) { p[ra] = rb; comps[0]--; }
    }

    public static void main(String[] args) {
        assert regionsBySlashesUpscaleDFS(new String[]{" /", "/ "}) == 2 : "DFS failed";
        assert regionsBySlashesDSU(new String[]{" /", "/ "}) == 2 : "DSU 2 regions failed";
        assert regionsBySlashesDSU(new String[]{"/\\", "\\/"}) == 5 : "Diamond 5 regions failed";
        assert regionsBySlashesDSU(new String[]{" "}) == 1 : "Empty 1x1";

        System.out.println("Execution completed successfully for RegionsCutBySlashes.");
    }
}
