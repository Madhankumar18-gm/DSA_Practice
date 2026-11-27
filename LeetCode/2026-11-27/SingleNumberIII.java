package Day26_BitManipulationAndMath;

import java.util.*;

/**
 * LeetCode 260: Single Number III
 *
 * Complexity:
 * - HashSet Tracking: O(N) time, O(N) space.
 * - XOR Rightmost Set Bit Partition: O(N) time, O(1) space.
 */
public class SingleNumberIII {

    public static int[] singleNumberHashSet(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int x : nums) {
            if (!set.add(x)) set.remove(x);
        }
        int[] res = new int[2];
        int idx = 0;
        for (int x : set) res[idx++] = x;
        return res;
    }

    public static int[] singleNumberXOR(int[] nums) {
        int xorAll = 0;
        for (int x : nums) xorAll ^= x;
        int diffBit = xorAll & (-xorAll);
        int a = 0, b = 0;
        for (int x : nums) {
            if ((x & diffBit) != 0) a ^= x;
            else b ^= x;
        }
        return new int[]{a, b};
    }

    public static void main(String[] args) {
        int[] r1 = singleNumberHashSet(new int[]{1, 2, 1, 3, 2, 5});
        Arrays.sort(r1);
        assert Arrays.equals(r1, new int[]{3, 5}) : "HashSet failed";
        int[] r2 = singleNumberXOR(new int[]{1, 2, 1, 3, 2, 5});
        Arrays.sort(r2);
        assert Arrays.equals(r2, new int[]{3, 5}) : "XOR failed";
        int[] r3 = singleNumberXOR(new int[]{-1, 0});
        Arrays.sort(r3);
        assert Arrays.equals(r3, new int[]{-1, 0}) : "Two element negative";

        System.out.println("Execution completed successfully for SingleNumberIII.");
    }
}
