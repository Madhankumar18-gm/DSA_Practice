package Day21_BinarySearchAndSorting;

import java.util.Arrays;

public class SortColorsDutchFlag {

    public static void sortColorsCounting(int[] nums) {
        if (nums == null) return;
        int c0 = 0, c1 = 0, c2 = 0;
        for (int x : nums) {
            if (x == 0) c0++;
            else if (x == 1) c1++;
            else c2++;
        }
        int idx = 0;
        while (c0-- > 0) nums[idx++] = 0;
        while (c1-- > 0) nums[idx++] = 1;
        while (c2-- > 0) nums[idx++] = 2;
    }

    public static void main(String[] args) {
        int[] a1 = {2, 0, 2, 1, 1, 0};
        sortColorsCounting(a1);
        assert Arrays.equals(a1, new int[]{0, 0, 1, 1, 2, 2}) : "Counting sort failed";
    }
}
