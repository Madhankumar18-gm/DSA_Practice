package Day22_SlidingWindowAndTwoPointers;

import java.util.Arrays;

/**
 * LeetCode 567: Permutation in String
 *
 * Complexity:
 * - Substring Sorting: O(N * K log K) time.
 * - Fixed Window Character Frequency Match: O(N) time, O(1) space.
 */
public class PermutationInString {

    public static boolean checkInclusionSorting(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() > s2.length()) return false;
        char[] a1 = s1.toCharArray();
        Arrays.sort(a1);
        String sorted1 = new String(a1);
        int k = s1.length();
        for (int i = 0; i <= s2.length() - k; i++) {
            char[] sub = s2.substring(i, i + k).toCharArray();
            Arrays.sort(sub);
            if (sorted1.equals(new String(sub))) return true;
        }
        return false;
    }

    public static boolean checkInclusionOptimal(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() > s2.length()) return false;
        int[] need = new int[26];
        int[] win = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            need[s1.charAt(i) - 'a']++;
            win[s2.charAt(i) - 'a']++;
        }
        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (need[i] == win[i]) matches++;
        }
        for (int i = s1.length(); i < s2.length(); i++) {
            if (matches == 26) return true;
            int rIdx = s2.charAt(i) - 'a';
            int lIdx = s2.charAt(i - s1.length()) - 'a';
            win[rIdx]++;
            if (win[rIdx] == need[rIdx]) matches++;
            else if (win[rIdx] == need[rIdx] + 1) matches--;

            win[lIdx]--;
            if (win[lIdx] == need[lIdx]) matches++;
            else if (win[lIdx] == need[lIdx] - 1) matches--;
        }
        return matches == 26;
    }

    public static void main(String[] args) {
        assert checkInclusionSorting("ab", "eidbaooo") : "Sorting check failed";
        assert checkInclusionOptimal("ab", "eidbaooo") : "Optimal true case";
        assert !checkInclusionOptimal("ab", "eidboaoo") : "Optimal false case";
        assert checkInclusionOptimal("a", "a") : "Exact single char";
        assert !checkInclusionOptimal("abcd", "ab") : "Longer s1 than s2";

        System.out.println("Execution completed successfully for PermutationInString.");
    }
}
