package Day22_SlidingWindowAndTwoPointers;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 76: Minimum Window Substring
 *
 * Complexity:
 * - HashMap Frequency Check: O(|S| * |T|) brute force.
 * - Sliding Window Two-Pointer: O(|S| + |T|) time, O(1) alphabet array space.
 */
public class MinimumWindowSubstring {

    public static String minWindowNaive(String s, String t) {
        if (s == null || t == null || s.length() < t.length() || t.isEmpty()) return "";
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        String best = "";
        for (int i = 0; i < s.length(); i++) {
            int[] cur = new int[128];
            for (int j = i; j < s.length(); j++) {
                cur[s.charAt(j)]++;
                if (covers(cur, need)) {
                    if (best.isEmpty() || (j - i + 1) < best.length()) {
                        best = s.substring(i, j + 1);
                    }
                    break;
                }
            }
        }
        return best;
    }

    private static boolean covers(int[] cur, int[] need) {
        for (int i = 0; i < 128; i++) {
            if (cur[i] < need[i]) return false;
        }
        return true;
    }

    public static String minWindowOptimal(String s, String t) {
        if (s == null || t == null || s.length() < t.length() || t.isEmpty()) return "";
        int[] need = new int[128];
        int required = 0;
        for (char c : t.toCharArray()) {
            if (need[c] == 0) required++;
            need[c]++;
        }
        int[] window = new int[128];
        int formed = 0, left = 0, minLen = Integer.MAX_VALUE, minStart = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window[c]++;
            if (need[c] > 0 && window[c] == need[c]) formed++;
            while (formed == required) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    minStart = left;
                }
                char lc = s.charAt(left++);
                if (need[lc] > 0 && window[lc] == need[lc]) formed--;
                window[lc]--;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }

    public static void main(String[] args) {
        assert "BANC".equals(minWindowNaive("ADOBECODEBANC", "ABC")) : "Naive failed";
        assert "BANC".equals(minWindowOptimal("ADOBECODEBANC", "ABC")) : "Optimal failed";
        assert "a".equals(minWindowOptimal("a", "a")) : "Single char match";
        assert "".equals(minWindowOptimal("a", "aa")) : "Insufficient length";
        assert "".equals(minWindowOptimal(null, "a")) : "Null input";

        System.out.println("Execution completed successfully for MinimumWindowSubstring.");
    }
}
