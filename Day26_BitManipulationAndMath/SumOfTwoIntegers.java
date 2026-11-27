package Day26_BitManipulationAndMath;

public class SumOfTwoIntegers {

    public static int getSumRecursive(int a, int b) {
        return b == 0 ? a : getSumRecursive(a ^ b, (a & b) << 1);
    }

    public static int getSumIterative(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }
        return a;
    }

    public static void main(String[] args) {
        assert getSumRecursive(1, 2) == 3 : "Recursive failed";
        assert getSumIterative(2, 3) == 5 : "Iterative positive failed";
        assert getSumIterative(-5, 12) == 7 : "Negative + Positive failed";
        assert getSumIterative(-4, -6) == -10 : "Both negative";
        assert getSumIterative(0, 0) == 0 : "Zeros";
    }
}
