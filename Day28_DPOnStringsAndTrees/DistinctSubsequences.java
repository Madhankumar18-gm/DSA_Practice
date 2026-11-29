package Day28_DPOnStringsAndTrees;

/**
 * LeetCode 115: Distinct Subsequences
 *
 * Complexity:
 * - 2D DP Table: O(M * N) time, O(M * N) space.
 * - 1D Reverse-Sweep DP: O(M * N) time, O(N) space.
 */
public class DistinctSubsequences {

    public static int numDistinct2D(String s, String t) {
        int m = s.length(), n = t.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) dp[i][0] = 1;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                dp[i][j] = dp[i - 1][j];
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[i][j] += dp[i - 1][j - 1];
                }
            }
        }
        return dp[m][n];
    }

    public static int numDistinct1D(String s, String t) {
        int m = s.length(), n = t.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= m; i++) {
            for (int j = n; j >= 1; j--) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        assert numDistinct2D("rabbbit", "rabbit") == 3 : "2D failed";
        assert numDistinct1D("babgbag", "bag") == 5 : "1D babgbag failed";
        assert numDistinct1D("abc", "") == 1 : "Empty target";
        assert numDistinct1D("a", "ab") == 0 : "Target longer than source";

        System.out.println("Execution completed successfully for DistinctSubsequences.");
    }
}
