package Day22_SlidingWindowAndTwoPointers;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 904: Fruit Into Baskets (Longest Subarray with At Most 2 Distinct Elements)
 *
 * Complexity:
 * - Brute Force Check: O(N^2) time.
 * - Sliding Window with HashMap: O(N) time, O(1) space (at most 3 keys in map).
 */
public class FruitIntoBaskets {

    public static int totalFruitNaive(int[] fruits) {
        if (fruits == null || fruits.length == 0) return 0;
        int max = 0;
        for (int i = 0; i < fruits.length; i++) {
            Map<Integer, Integer> seen = new HashMap<>();
            for (int j = i; j < fruits.length; j++) {
                seen.put(fruits[j], 1);
                if (seen.size() > 2) break;
                max = Math.max(max, j - i + 1);
            }
        }
        return max;
    }

    public static int totalFruitOptimal(int[] fruits) {
        if (fruits == null || fruits.length == 0) return 0;
        Map<Integer, Integer> counts = new HashMap<>();
        int left = 0, maxFruits = 0;
        for (int right = 0; right < fruits.length; right++) {
            counts.put(fruits[right], counts.getOrDefault(fruits[right], 0) + 1);
            while (counts.size() > 2) {
                int f = fruits[left++];
                int c = counts.get(f) - 1;
                if (c == 0) counts.remove(f);
                else counts.put(f, c);
            }
            maxFruits = Math.max(maxFruits, right - left + 1);
        }
        return maxFruits;
    }

    public static void main(String[] args) {
        assert totalFruitNaive(new int[]{1, 2, 1}) == 3 : "Naive failed";
        assert totalFruitOptimal(new int[]{0, 1, 2, 2}) == 3 : "Test 2 failed";
        assert totalFruitOptimal(new int[]{1, 2, 3, 2, 2}) == 4 : "Test 3 failed";
        assert totalFruitOptimal(new int[]{5}) == 1 : "Single tree";
        assert totalFruitOptimal(null) == 0 : "Null input";

        System.out.println("Execution completed successfully for FruitIntoBaskets.");
    }
}
