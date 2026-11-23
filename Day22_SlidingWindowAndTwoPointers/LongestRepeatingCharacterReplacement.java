package Day22_SlidingWindowAndTwoPointers;

/**
 * LeetCode 424: Longest Repeating Character Replacement
 *
 * Complexity:
 * - Brute Force Check Substrings: O(N^2) time.
 * - Monotonic Non-Shrinking Sliding Window: O(N) time, O(1) space.
 */
public class LongestRepeatingCharacterReplacement {

    public static int characterReplacementNaive(String s, int k) {
        if (s == null || s.isEmpty()) return 0;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] freq = new int[26];
            int maxFreq = 0;
            for (int j = i; j < s.length(); j++) {
                maxFreq = Math.max(maxFreq, ++freq[s.charAt(j) - 'A']);
                if ((j - i + 1) - maxFreq <= k) {
                    best = Math.max(best, j - i + 1);
                }
            }
        }
        return best;
    }

    public static int characterReplacementOptimal(String s, int k) {
        if (s == null || s.isEmpty()) return 0;
        int[] freq = new int[26];
        int left = 0, maxFreq = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            maxFreq = Math.max(maxFreq, ++freq[s.charAt(right) - 'A']);
            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left++) - 'A']--;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        assert characterReplacementNaive("ABAB", 2) == 4 : "Naive failed";
        assert characterReplacementOptimal("ABAB", 2) == 4 : "Optimal ABAB failed";
        assert characterReplacementOptimal("AABABBA", 1) == 4 : "Optimal AABABBA failed";
        assert characterReplacementOptimal("AAAA", 0) == 4 : "Zero replacements";
        assert characterReplacementOptimal(null, 2) == 0 : "Null string";

        System.out.println("Execution completed successfully for LongestRepeatingCharacterReplacement.");
    }
}
