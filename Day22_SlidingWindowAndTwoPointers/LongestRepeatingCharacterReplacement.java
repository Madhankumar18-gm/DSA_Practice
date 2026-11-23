package Day22_SlidingWindowAndTwoPointers;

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

    public static void main(String[] args) {
        assert characterReplacementNaive("ABAB", 2) == 4 : "Naive failed";
    }
}
