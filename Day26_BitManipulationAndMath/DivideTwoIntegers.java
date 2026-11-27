package Day26_BitManipulationAndMath;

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

    public static void main(String[] args) {
        assert divideLinear(10, 3) == 3 : "Linear 10/3 failed";
    }
}
