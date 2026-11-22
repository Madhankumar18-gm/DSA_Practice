package Day21_BinarySearchAndSorting;

import java.util.Arrays;

public class FindFirstAndLastPosition {

    public static int[] searchRangeNaive(int[] nums, int target) {
        if (nums == null || nums.length == 0) return new int[]{-1, -1};
        int first = -1, last = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                if (first == -1) first = i;
                last = i;
            }
        }
        return new int[]{first, last};
    }

    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        assert Arrays.equals(searchRangeNaive(nums, 8), new int[]{3, 4}) : "Naive failed";
    }
}
