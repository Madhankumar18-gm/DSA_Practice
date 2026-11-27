package Day26_BitManipulationAndMath;

/**
 * LeetCode 50: Pow(x, n)
 *
 * Complexity:
 * - Recursive Binary Exponentiation: O(log |N|) time, O(log |N|) stack space.
 * - Iterative Binary Exponentiation: O(log |N|) time, O(1) space.
 */
public class BinaryExponentiationPow {

    public static double myPowRecursive(double x, int n) {
        long N = n;
        if (N < 0) {
            x = 1.0 / x;
            N = -N;
        }
        return fastPow(x, N);
    }

    private static double fastPow(double x, long n) {
        if (n == 0) return 1.0;
        double half = fastPow(x, n / 2);
        return (n % 2 == 0) ? half * half : half * half * x;
    }

    public static double myPowIterative(double x, int n) {
        long N = n;
        if (N < 0) {
            x = 1.0 / x;
            N = -N;
        }
        double ans = 1.0, curr = x;
        while (N > 0) {
            if ((N & 1L) == 1L) ans *= curr;
            curr *= curr;
            N >>= 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        assert Math.abs(myPowRecursive(2.0, 10) - 1024.0) < 1e-9 : "Recursive failed";
        assert Math.abs(myPowIterative(2.1, 3) - 9.261) < 1e-6 : "Iterative 2.1^3 failed";
        assert Math.abs(myPowIterative(2.0, -2) - 0.25) < 1e-9 : "Negative exponent";
        assert Math.abs(myPowIterative(1.0, Integer.MIN_VALUE) - 1.0) < 1e-9 : "MIN_VALUE exponent";
        assert Math.abs(myPowIterative(5.0, 0) - 1.0) < 1e-9 : "Zero exponent";

        System.out.println("Execution completed successfully for BinaryExponentiationPow.");
    }
}
