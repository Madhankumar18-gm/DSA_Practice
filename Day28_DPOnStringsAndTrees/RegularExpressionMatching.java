package Day28_DPOnStringsAndTrees;

/**
 * LeetCode 10: Regular Expression Matching
 *
 * Complexity:
 * - Top-Down Memoization: O(M * N) time, O(M * N) space.
 * - Bottom-Up 2D DP: O(M * N) time, O(M * N) space.
 */
public class RegularExpressionMatching {

    public static boolean isMatchMemo(String s, String p) {
        Boolean[][] memo = new Boolean[s.length() + 1][p.length() + 1];
        return dfsMatch(0, 0, s, p, memo);
    }

    private static boolean dfsMatch(int i, int j, String s, String p, Boolean[][] memo) {
        if (memo[i][j] != null) return memo[i][j];
        if (j == p.length()) return memo[i][j] = (i == s.length());
        boolean firstMatch = (i < s.length() && (p.charAt(j) == s.charAt(i) || p.charAt(j) == '.'));
        boolean ans;
        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            ans = dfsMatch(i, j + 2, s, p, memo) || (firstMatch && dfsMatch(i + 1, j, s, p, memo));
        } else {
            ans = firstMatch && dfsMatch(i + 1, j + 1, s, p, memo);
        }
        return memo[i][j] = ans;
    }

    public static boolean isMatchBottomUp(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        for (int j = 2; j <= n; j++) {
            if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 2];
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    dp[i][j] = dp[i][j - 2];
                    char prev = p.charAt(j - 2);
                    if (prev == '.' || prev == s.charAt(i - 1)) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                    }
                } else if (pc == '.' || pc == s.charAt(i - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) {
        assert !isMatchMemo("aa", "a") : "Memo aa vs a";
        assert isMatchMemo("ab", ".*") : "Memo .* failed";
        assert isMatchBottomUp("aab", "c*a*b") : "BottomUp c*a*b failed";
        assert !isMatchBottomUp("mississippi", "mis*is*p*.") : "Mississippi false";

        System.out.println("Execution completed successfully for RegularExpressionMatching.");
    }
}
