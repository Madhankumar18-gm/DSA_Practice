package Day28_DPOnStringsAndTrees;

/**
 * LeetCode 91: Decode Ways
 *
 * Complexity:
 * - Top-Down Memoization: O(N) time, O(N) space.
 * - Rolling Space-Optimized DP: O(N) time, O(1) space.
 */
public class DecodeWaysDP {

    public static int numDecodingsMemo(String s) {
        if (s == null || s.isEmpty()) return 0;
        Integer[] memo = new Integer[s.length()];
        return decode(0, s, memo);
    }

    private static int decode(int i, String s, Integer[] memo) {
        if (i == s.length()) return 1;
        if (s.charAt(i) == '0') return 0;
        if (memo[i] != null) return memo[i];
        int ways = decode(i + 1, s, memo);
        if (i + 1 < s.length()) {
            int two = (s.charAt(i) - '0') * 10 + (s.charAt(i + 1) - '0');
            if (two <= 26) ways += decode(i + 2, s, memo);
        }
        return memo[i] = ways;
    }

    public static int numDecodingsOptimal(String s) {
        if (s == null || s.isEmpty() || s.charAt(0) == '0') return 0;
        int prev2 = 1, prev1 = 1;
        for (int i = 1; i < s.length(); i++) {
            int cur = 0;
            if (s.charAt(i) != '0') cur += prev1;
            int two = (s.charAt(i - 1) - '0') * 10 + (s.charAt(i) - '0');
            if (two >= 10 && two <= 26) cur += prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        assert numDecodingsMemo("226") == 3 : "Memo 226 failed";
        assert numDecodingsOptimal("226") == 3 : "Optimal 226 failed";
        assert numDecodingsOptimal("12") == 2 : "Optimal 12 failed";
        assert numDecodingsOptimal("06") == 0 : "Leading zero";
        assert numDecodingsOptimal("10") == 1 : "Single 10";

        System.out.println("Execution completed successfully for DecodeWaysDP.");
    }
}
