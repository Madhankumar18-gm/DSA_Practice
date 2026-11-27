package Day26_BitManipulationAndMath;

public class ReverseBits {

    public static int reverseBitsLoop(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            res = (res << 1) | (n & 1);
            n >>>= 1;
        }
        return res;
    }

    public static void main(String[] args) {
        assert reverseBitsLoop(43261596) == 964176192 : "Loop reverse failed";
    }
}
