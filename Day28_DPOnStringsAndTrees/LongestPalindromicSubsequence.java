package Day28_DPOnStringsAndTrees;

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

    public static void main(String[] args) {
        assert longestPalindromeSubseq2D("bbbab") == 4 : "2D failed";
    }
}
