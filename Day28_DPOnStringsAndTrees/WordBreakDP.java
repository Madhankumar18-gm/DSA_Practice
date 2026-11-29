package Day28_DPOnStringsAndTrees;

import java.util.*;

/**
 * LeetCode 139: Word Break
 *
 * Complexity:
 * - Top-Down Memoization: O(N^2) time, O(N) space.
 * - Bottom-Up 1D DP: O(N^2) time, O(N) space.
 */
public class WordBreakDP {

    public static boolean wordBreakMemo(String s, List<String> wordDict) {
        if (s == null || wordDict == null) return false;
        Set<String> dict = new HashSet<>(wordDict);
        Boolean[] memo = new Boolean[s.length()];
        return canBreak(0, s, dict, memo);
    }

    private static boolean canBreak(int idx, String s, Set<String> dict, Boolean[] memo) {
        if (idx == s.length()) return true;
        if (memo[idx] != null) return memo[idx];
        for (int end = idx + 1; end <= s.length(); end++) {
            if (dict.contains(s.substring(idx, end)) && canBreak(end, s, dict, memo)) {
                return memo[idx] = true;
            }
        }
        return memo[idx] = false;
    }

    public static boolean wordBreakDP(String s, List<String> wordDict) {
        if (s == null || wordDict == null) return false;
        Set<String> dict = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        assert wordBreakMemo("leetcode", Arrays.asList("leet", "code")) : "Memo failed";
        assert wordBreakDP("applepenapple", Arrays.asList("apple", "pen")) : "DP failed";
        assert !wordBreakDP("catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat")) : "Impossible segmentation";
        assert wordBreakDP("", Collections.singletonList("a")) : "Empty string = true";
        assert !wordBreakDP("a", Collections.emptyList()) : "Empty dict";

        System.out.println("Execution completed successfully for WordBreakDP.");
    }
}
