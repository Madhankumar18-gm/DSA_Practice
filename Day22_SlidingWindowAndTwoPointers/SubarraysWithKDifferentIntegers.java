package Day22_SlidingWindowAndTwoPointers;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 992: Subarrays with K Different Integers
 *
 * Complexity:
 * - Brute Force Enumeration: O(N^2) time.
 * - Two-Pass AtMost(K) - AtMost(K-1) Sliding Window: O(N) time, O(N) space.
 */
public class SubarraysWithKDifferentIntegers {

    public static int subarraysWithKDistinctNaive(int[] nums, int k) {
        if (nums == null || k <= 0) return 0;
        int total = 0;
        for (int i = 0; i < nums.length; i++) {
            Map<Integer, Integer> freq = new HashMap<>();
            for (int j = i; j < nums.length; j++) {
                freq.put(nums[j], 1);
                if (freq.size() == k) total++;
                else if (freq.size() > k) break;
            }
        }
        return total;
    }

    public static int subarraysWithKDistinctOptimal(int[] nums, int k) {
        if (nums == null || k <= 0) return 0;
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }

    private static int atMostK(int[] nums, int k) {
        if (k <= 0) return 0;
        Map<Integer, Integer> counts = new HashMap<>();
        int left = 0, total = 0;
        for (int right = 0; right < nums.length; right++) {
            counts.put(nums[right], counts.getOrDefault(nums[right], 0) + 1);
            while (counts.size() > k) {
                int lv = nums[left++];
                int c = counts.get(lv) - 1;
                if (c == 0) counts.remove(lv);
                else counts.put(lv, c);
            }
            total += (right - left + 1);
        }
        return total;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 1, 2, 3};
        assert subarraysWithKDistinctNaive(a1, 2) == 7 : "Naive failed";
        assert subarraysWithKDistinctOptimal(a1, 2) == 7 : "Optimal k=2 failed";
        assert subarraysWithKDistinctOptimal(new int[]{1, 2, 1, 3, 4}, 3) == 3 : "Optimal k=3 failed";
        assert subarraysWithKDistinctOptimal(new int[]{1, 1, 1}, 1) == 6 : "All identical k=1";
        assert subarraysWithKDistinctOptimal(null, 2) == 0 : "Null array";

        System.out.println("Execution completed successfully for SubarraysWithKDifferentIntegers.");
    }
}
