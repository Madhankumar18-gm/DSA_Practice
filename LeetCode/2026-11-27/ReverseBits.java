package Day26_BitManipulationAndMath;

/**
 * LeetCode 190: Reverse Bits
 *
 * Complexity:
 * - 32-Iteration Shift Loop: O(1) time (32 iterations), O(1) space.
 * - Parallel Divide-and-Conquer Bit Swap: O(1) time (5 bit operations), O(1) space.
 */
public class ReverseBits {

    public static int reverseBitsLoop(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            res = (res << 1) | (n & 1);
            n >>>= 1;
        }
        return res;
    }

    public static int reverseBitsMask(int n) {
        n = (n >>> 16) | (n << 16);
        n = ((n & 0xff00ff00) >>> 8) | ((n & 0x00ff00ff) << 8);
        n = ((n & 0xf0f0f0f0) >>> 4) | ((n & 0x0f0f0f0f) << 4);
        n = ((n & 0xcccccccc) >>> 2) | ((n & 0x33333333) << 2);
        n = ((n & 0xaaaaaaaa) >>> 1) | ((n & 0x55555555) << 1);
        return n;
    }

    public static void main(String[] args) {
        assert reverseBitsLoop(43261596) == 964176192 : "Loop reverse failed";
        assert reverseBitsMask(43261596) == 964176192 : "Mask reverse failed";
        assert reverseBitsMask(-3) == -1073741825 : "Negative unsigned failed";
        assert reverseBitsMask(0) == 0 : "Zero";
        assert reverseBitsMask(-1) == -1 : "All 1s";

        System.out.println("Execution completed successfully for ReverseBits.");
    }
}
