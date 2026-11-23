package Day22_SlidingWindowAndTwoPointers;

import java.util.Arrays;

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

    public static void main(String[] args) {
        assert checkInclusionSorting("ab", "eidbaooo") : "Sorting check failed";
    }
}
