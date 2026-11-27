package Day26_BitManipulationAndMath;

import java.util.Arrays;

public class CountingBits {

    public static int[] countBitsNaive(int n) {
        int[] ans = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            int x = i, cnt = 0;
            while (x != 0) {
                x &= (x - 1);
                cnt++;
            }
            ans[i] = cnt;
        }
        return ans;
    }

    public static void main(String[] args) {
        assert Arrays.equals(countBitsNaive(2), new int[]{0, 1, 1}) : "Naive n=2 failed";
    }
}
