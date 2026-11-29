package Day28_DPOnStringsAndTrees;

/**
 * LeetCode 516: Longest Palindromic Subsequence
 *
 * Complexity:
 * - Interval 2D DP: O(N^2) time, O(N^2) space.
 * - Rolling 1D Interval DP: O(N^2) time, O(N) space.
 */
public class LongestPalindromicSubsequence {

    public static int longestPalindromeSubseq2D(String s) {
        if (s == null || s.isEmpty()) return 0;
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = 2 + dp[i + 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }

    public static int longestPalindromeSubseq1D(String s) {
        if (s == null || s.isEmpty()) return 0;
        int n = s.length();
        int[] dp = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = 1;
            int prevDiag = 0;
            for (int j = i + 1; j < n; j++) {
                int temp = dp[j];
                if (s.charAt(i) == s.charAt(j)) {
                    dp[j] = 2 + prevDiag;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                prevDiag = temp;
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        assert longestPalindromeSubseq2D("bbbab") == 4 : "2D failed";
        assert longestPalindromeSubseq1D("bbbab") == 4 : "1D bbbab failed";
        assert longestPalindromeSubseq1D("cbbd") == 2 : "1D cbbd failed";
        assert longestPalindromeSubseq1D("a") == 1 : "Single char";
        assert longestPalindromeSubseq1D(null) == 0 : "Null string";

        System.out.println("Execution completed successfully for LongestPalindromicSubsequence.");
    }
}
