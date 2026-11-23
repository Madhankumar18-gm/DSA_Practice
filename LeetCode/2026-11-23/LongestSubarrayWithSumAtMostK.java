package Day22_SlidingWindowAndTwoPointers;

/**
 * LeetCode 209: Minimum Size Subarray Sum
 *
 * Complexity:
 * - Prefix Sum + Binary Search: O(N log N) time, O(N) space.
 * - Positive-Array Sliding Window: O(N) time, O(1) space.
 */
public class LongestSubarrayWithSumAtMostK {

    public static int minSubArrayLenNaive(int target, int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int minLen = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum >= target) {
                    minLen = Math.min(minLen, j - i + 1);
                    break;
                }
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    public static int minSubArrayLenOptimal(int target, int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int left = 0, sum = 0, minLen = Integer.MAX_VALUE;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left++];
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    public static void main(String[] args) {
        assert minSubArrayLenNaive(7, new int[]{2, 3, 1, 2, 4, 3}) == 2 : "Naive failed";
        assert minSubArrayLenOptimal(7, new int[]{2, 3, 1, 2, 4, 3}) == 2 : "Optimal failed";
        assert minSubArrayLenOptimal(4, new int[]{1, 4, 4}) == 1 : "Single element meets target";
        assert minSubArrayLenOptimal(11, new int[]{1, 1, 1, 1, 1}) == 0 : "Insufficient sum";
        assert minSubArrayLenOptimal(5, null) == 0 : "Null array";

        System.out.println("Execution completed successfully for LongestSubarrayWithSumAtMostK.");
    }
}
