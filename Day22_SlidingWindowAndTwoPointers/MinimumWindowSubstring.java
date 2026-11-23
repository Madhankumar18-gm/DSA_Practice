package Day22_SlidingWindowAndTwoPointers;

import java.util.HashMap;
import java.util.Map;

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

    public static void main(String[] args) {
        assert "BANC".equals(minWindowNaive("ADOBECODEBANC", "ABC")) : "Naive failed";
    }
}
