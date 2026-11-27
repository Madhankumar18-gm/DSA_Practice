package Day26_BitManipulationAndMath;

/**
 * LeetCode 29: Divide Two Integers (Without *, /, %)
 *
 * Complexity:
 * - Exponential Bit-Shift Doubling: O((log N)^2) time, O(1) space.
 */
public class DivideTwoIntegers {

    public static int divideLinear(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
        boolean neg = (dividend < 0) ^ (divisor < 0);
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);
        if (b == 1) return (int) (neg ? -a : a);
        int q = 0;
        while (a >= b) {
            a -= b;
            q++;
        }
        return neg ? -q : q;
    }

    public static int divideBitShift(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
        boolean neg = (dividend < 0) ^ (divisor < 0);
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);
        int res = 0;
        while (a >= b) {
            long temp = b, mult = 1;
            while (a >= (temp << 1)) {
                temp <<= 1;
                mult <<= 1;
            }
            a -= temp;
            res += mult;
        }
        return neg ? -res : res;
    }

    public static void main(String[] args) {
        assert divideLinear(10, 3) == 3 : "Linear 10/3 failed";
        assert divideBitShift(10, 3) == 3 : "Shift 10/3 failed";
        assert divideBitShift(7, -3) == -2 : "Shift 7/-3 failed";
        assert divideBitShift(Integer.MIN_VALUE, -1) == Integer.MAX_VALUE : "Overflow clamp";
        assert divideBitShift(0, 5) == 0 : "Zero dividend";

        System.out.println("Execution completed successfully for DivideTwoIntegers.");
    }
}
