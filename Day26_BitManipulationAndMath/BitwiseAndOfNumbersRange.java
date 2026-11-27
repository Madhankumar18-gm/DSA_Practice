package Day26_BitManipulationAndMath;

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
}
