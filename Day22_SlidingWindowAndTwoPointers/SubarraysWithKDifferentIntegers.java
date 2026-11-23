package Day22_SlidingWindowAndTwoPointers;

import java.util.HashMap;
import java.util.Map;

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

    public static void main(String[] args) {
        int[] a1 = {1, 2, 1, 2, 3};
        assert subarraysWithKDistinctNaive(a1, 2) == 7 : "Naive failed";
    }
}
