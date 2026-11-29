package Day28_DPOnStringsAndTrees;

/**
 * LeetCode 44: Wildcard Matching
 *
 * Complexity:
 * - Bottom-Up 2D DP: O(M * N) time, O(M * N) space.
 * - Greedy Two-Pointer Backtracking on '*': O(M * N) worst, O(M + N) average, O(1) space.
 */
public class WildcardMatchingDP {

    public static boolean isMatchDP(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        for (int j = 1; j <= n; j++) {
            if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 1];
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                } else if (pc == '?' || pc == s.charAt(i - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }
        return dp[m][n];
    }

    public static boolean isMatchGreedy(String s, String p) {
        int si = 0, pi = 0, starIdx = -1, matchIdx = 0;
        while (si < s.length()) {
            if (pi < p.length() && (p.charAt(pi) == '?' || p.charAt(pi) == s.charAt(si))) {
                si++;
                pi++;
            } else if (pi < p.length() && p.charAt(pi) == '*') {
                starIdx = pi++;
                matchIdx = si;
            } else if (starIdx != -1) {
                pi = starIdx + 1;
                si = ++matchIdx;
            } else {
                return false;
            }
        }
        while (pi < p.length() && p.charAt(pi) == '*') pi++;
        return pi == p.length();
    }

    public static void main(String[] args) {
        assert !isMatchDP("aa", "a") : "DP aa vs a";
        assert isMatchDP("adceb", "*a*b") : "DP wildcard match";
        assert isMatchGreedy("adceb", "*a*b") : "Greedy wildcard match";
        assert !isMatchGreedy("acdcb", "a*c?b") : "Greedy mismatch";
        assert isMatchGreedy("", "***") : "Empty vs stars";

        System.out.println("Execution completed successfully for WildcardMatchingDP.");
    }
}
