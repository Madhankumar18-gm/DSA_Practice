package Day21_BinarySearchAndSorting;

import java.util.Arrays;

/**
 * LeetCode 75: Sort Colors (Dutch National Flag Algorithm)
 *
 * Complexity:
 * - Two-Pass Counting Sort: O(2N) time, O(1) space.
 * - One-Pass 3-Pointer Partitioning: O(N) time, O(1) space.
 */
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

    public static void sortColorsDutchFlag(int[] nums) {
        if (nums == null || nums.length < 2) return;
        int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                int tmp = nums[low];
                nums[low++] = nums[mid];
                nums[mid++] = tmp;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                int tmp = nums[mid];
                nums[mid] = nums[high];
                nums[high--] = tmp;
            }
        }
    }

    public static void main(String[] args) {
        int[] a1 = {2, 0, 2, 1, 1, 0};
        sortColorsCounting(a1);
        assert Arrays.equals(a1, new int[]{0, 0, 1, 1, 2, 2}) : "Counting sort failed";
        int[] a2 = {2, 0, 2, 1, 1, 0};
        sortColorsDutchFlag(a2);
        assert Arrays.equals(a2, new int[]{0, 0, 1, 1, 2, 2}) : "Dutch Flag failed";
        int[] a3 = {2, 0, 1};
        sortColorsDutchFlag(a3);
        assert Arrays.equals(a3, new int[]{0, 1, 2}) : "Three elements failed";
        int[] single = {1};
        sortColorsDutchFlag(single);
        assert single[0] == 1 : "Single element";
        sortColorsDutchFlag(null);

        System.out.println("Execution completed successfully for SortColorsDutchFlag.");
    }
}
