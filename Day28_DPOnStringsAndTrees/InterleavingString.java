package Day28_DPOnStringsAndTrees;

/**
 * LeetCode 97: Interleaving String
 *
 * Complexity:
 * - 2D Boolean DP: O(M * N) time, O(M * N) space.
 * - Rolling 1D Boolean DP: O(M * N) time, O(N) space.
 */
public class InterleavingString {

    public static boolean isInterleave2D(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) return false;
        int m = s1.length(), n = s2.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i > 0 && dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(i + j - 1)) dp[i][j] = true;
                if (j > 0 && dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1)) dp[i][j] = true;
            }
        }
        return dp[m][n];
    }

    public static boolean isInterleave1D(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) return false;
        int m = s1.length(), n = s2.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int j = 1; j <= n; j++) {
            dp[j] = dp[j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
        }
        for (int i = 1; i <= m; i++) {
            dp[0] = dp[0] && s1.charAt(i - 1) == s3.charAt(i - 1);
            for (int j = 1; j <= n; j++) {
                dp[j] = (dp[j] && s1.charAt(i - 1) == s3.charAt(i + j - 1))
                     || (dp[j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1));
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        assert isInterleave2D("aabcc", "dbbca", "aadbbcbcac") : "2D interleave true";
        assert isInterleave1D("aabcc", "dbbca", "aadbbcbcac") : "1D interleave true";
        assert !isInterleave1D("aabcc", "dbbca", "aadbbbaccc") : "1D interleave false";
        assert isInterleave1D("", "", "") : "All empty";

        System.out.println("Execution completed successfully for InterleavingString.");
    }
}
