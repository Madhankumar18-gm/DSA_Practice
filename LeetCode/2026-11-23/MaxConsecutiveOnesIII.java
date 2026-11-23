package Day22_SlidingWindowAndTwoPointers;

/**
 * LeetCode 1004: Max Consecutive Ones III
 *
 * Complexity:
 * - Brute Force Zero Counting: O(N^2) time.
 * - Sliding Window Zero Budget: O(N) time, O(1) space.
 */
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

    public static int longestOnesOptimal(int[] nums, int k) {
        if (nums == null || nums.length == 0) return 0;
        int left = 0, zeros = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeros++;
            while (zeros > k) {
                if (nums[left++] == 0) zeros--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        assert longestOnesNaive(a1, 2) == 6 : "Naive failed";
        assert longestOnesOptimal(a1, 2) == 6 : "Optimal failed";
        int[] a2 = {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1};
        assert longestOnesOptimal(a2, 3) == 10 : "Long array failed";
        assert longestOnesOptimal(new int[]{0, 0, 0}, 0) == 0 : "All zeros k=0";
        assert longestOnesOptimal(null, 2) == 0 : "Null array";

        System.out.println("Execution completed successfully for MaxConsecutiveOnesIII.");
    }
}
