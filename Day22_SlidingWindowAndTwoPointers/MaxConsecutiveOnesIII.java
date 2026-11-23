package Day22_SlidingWindowAndTwoPointers;

public class MaxConsecutiveOnesIII {

    public static int longestOnesNaive(int[] nums, int k) {
        if (nums == null || nums.length == 0) return 0;
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            int zeros = 0;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] == 0) zeros++;
                if (zeros > k) break;
                best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }
}
