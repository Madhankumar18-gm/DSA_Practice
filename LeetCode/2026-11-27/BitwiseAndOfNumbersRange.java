package Day26_BitManipulationAndMath;

/**
 * LeetCode 201: Bitwise AND of Numbers Range
 *
 * Complexity:
 * - Bit Shift Common Prefix: O(1) time (at most 32 shifts), O(1) space.
 * - Brian Kernighan n & (n - 1): O(1) time, O(1) space.
 */
public class BitwiseAndOfNumbersRange {

    public static int rangeBitwiseAndShift(int left, int right) {
        int shift = 0;
        while (left < right) {
            left >>= 1;
            right >>= 1;
            shift++;
        }
        return left << shift;
    }

    public static int rangeBitwiseAndKernighan(int left, int right) {
        while (left < right) {
            right = right & (right - 1);
        }
        return right;
    }

    public static void main(String[] args) {
        assert rangeBitwiseAndShift(5, 7) == 4 : "Shift [5,7] failed";
        assert rangeBitwiseAndKernighan(5, 7) == 4 : "Kernighan [5,7] failed";
        assert rangeBitwiseAndKernighan(1, 2147483647) == 0 : "Full range failed";
        assert rangeBitwiseAndKernighan(0, 0) == 0 : "Zero range";
        assert rangeBitwiseAndKernighan(12, 12) == 12 : "Equal bounds";

        System.out.println("Execution completed successfully for BitwiseAndOfNumbersRange.");
    }
}
