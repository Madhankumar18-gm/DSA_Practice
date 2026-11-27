package Day26_BitManipulationAndMath;

public class SumOfTwoIntegers {

    public static int getSumRecursive(int a, int b) {
        return b == 0 ? a : getSumRecursive(a ^ b, (a & b) << 1);
    }

    public static void main(String[] args) {
        assert getSumRecursive(1, 2) == 3 : "Recursive failed";
    }
}
