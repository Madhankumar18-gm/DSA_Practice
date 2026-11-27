package Day26_BitManipulationAndMath;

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

    public static void main(String[] args) {
        assert Math.abs(myPowRecursive(2.0, 10) - 1024.0) < 1e-9 : "Recursive failed";
    }
}
