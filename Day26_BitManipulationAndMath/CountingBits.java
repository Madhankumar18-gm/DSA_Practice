package Day26_BitManipulationAndMath;

import java.util.Arrays;

/**
 * LeetCode 338: Counting Bits
 *
 * Complexity:
 * - Kernighan Loop per Number: O(N log N) time.
 * - Bitwise DP dp[i] = dp[i >> 1] + (i & 1): O(N) time, O(N) output space.
 */
public class CountingBits {

    public static int[] countBitsNaive(int n) {
        int[] ans = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            int x = i, cnt = 0;
            while (x != 0) {
                x &= (x - 1);
                cnt++;
            }
            ans[i] = cnt;
        }
        return ans;
    }

    public static int[] countBitsDP(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i >> 1] + (i & 1);
        }
        return dp;
    }

    public static void main(String[] args) {
        assert Arrays.equals(countBitsNaive(2), new int[]{0, 1, 1}) : "Naive n=2 failed";
        assert Arrays.equals(countBitsDP(5), new int[]{0, 1, 1, 2, 1, 2}) : "DP n=5 failed";
        assert Arrays.equals(countBitsDP(0), new int[]{0}) : "n=0 failed";

        System.out.println("Execution completed successfully for CountingBits.");
    }
}
