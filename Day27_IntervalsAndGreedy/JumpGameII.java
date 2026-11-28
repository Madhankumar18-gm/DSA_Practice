package Day27_IntervalsAndGreedy;

import java.util.Arrays;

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

    public static void main(String[] args) {
        assert jumpDP(new int[]{2, 3, 1, 1, 4}) == 2 : "DP failed";
    }
}
