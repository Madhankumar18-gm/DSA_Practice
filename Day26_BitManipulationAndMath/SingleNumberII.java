package Day26_BitManipulationAndMath;

/**
 * LeetCode 137: Single Number II
 *
 * Complexity:
 * - 32-Bit Position Counting: O(32 * N) time, O(1) space.
 * - Digital Logic Circuit (ones, twos): O(N) time, O(1) space.
 */
public class SingleNumberII {

    public static int singleNumberBitCount(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int ans = 0;
        for (int b = 0; b < 32; b++) {
            int sum = 0;
            for (int num : nums) {
                sum += (num >> b) & 1;
            }
            if (sum % 3 != 0) ans |= (1 << b);
        }
        return ans;
    }

    public static int singleNumberStateMachine(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int ones = 0, twos = 0;
        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }
        return ones;
    }

    public static void main(String[] args) {
        assert singleNumberBitCount(new int[]{2, 2, 3, 2}) == 3 : "BitCount failed";
        assert singleNumberStateMachine(new int[]{0, 1, 0, 1, 0, 1, 99}) == 99 : "StateMachine failed";
        assert singleNumberStateMachine(new int[]{-2, -2, 1, -2}) == 1 : "Negative numbers failed";
        assert singleNumberStateMachine(new int[]{42}) == 42 : "Single element";

        System.out.println("Execution completed successfully for SingleNumberII.");
    }
}
