package Day26_BitManipulationAndMath;

public class SumOfTwoIntegers {

    public static int getSumRecursive(int a, int b) {
        return b == 0 ? a : getSumRecursive(a ^ b, (a & b) << 1);
    }
}
