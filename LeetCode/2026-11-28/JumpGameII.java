package Day27_IntervalsAndGreedy;

import java.util.Arrays;

/**
 * LeetCode 45: Jump Game II
 *
 * Complexity:
 * - Dynamic Programming: O(N^2) time, O(N) space.
 * - Greedy Implicit BFS Range: O(N) time, O(1) space.
 */
public class JumpGameII {

    public static int jumpDP(int[] nums) {
        if (nums == null || nums.length <= 1) return 0;
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, Integer.MAX_VALUE / 2);
        dp[0] = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= nums[i] && i + j < n; j++) {
                dp[i + j] = Math.min(dp[i + j], dp[i] + 1);
            }
        }
        return dp[n - 1];
    }

    public static int jumpGreedy(int[] nums) {
        if (nums == null || nums.length <= 1) return 0;
        int jumps = 0, currentEnd = 0, farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        assert jumpDP(new int[]{2, 3, 1, 1, 4}) == 2 : "DP failed";
        assert jumpGreedy(new int[]{2, 3, 0, 1, 4}) == 2 : "Greedy failed";
        assert jumpGreedy(new int[]{0}) == 0 : "Single element = 0 jumps";

        System.out.println("Execution completed successfully for JumpGameII.");
    }
}
