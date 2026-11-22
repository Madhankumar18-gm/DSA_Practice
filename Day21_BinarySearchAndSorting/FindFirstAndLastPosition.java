package Day21_BinarySearchAndSorting;

import java.util.Arrays;

/**
 * LeetCode 34: Find First and Last Position of Element in Sorted Array
 *
 * Complexity:
 * - Linear Scan: O(N) time, O(1) space.
 * - Dual Binary Search: O(log N) time, O(1) space.
 */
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

    public static int[] searchRangeOptimal(int[] nums, int target) {
        if (nums == null || nums.length == 0) return new int[]{-1, -1};
        int first = findBound(nums, target, true);
        if (first == -1) return new int[]{-1, -1};
        int last = findBound(nums, target, false);
        return new int[]{first, last};
    }

    private static int findBound(int[] nums, int target, boolean isFirst) {
        int left = 0, right = nums.length - 1, ans = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                ans = mid;
                if (isFirst) right = mid - 1;
                else left = mid + 1;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        assert Arrays.equals(searchRangeNaive(nums, 8), new int[]{3, 4}) : "Naive failed";
        assert Arrays.equals(searchRangeOptimal(nums, 8), new int[]{3, 4}) : "Optimal target 8 failed";
        assert Arrays.equals(searchRangeOptimal(nums, 6), new int[]{-1, -1}) : "Missing failed";
        assert Arrays.equals(searchRangeOptimal(new int[]{2, 2, 2, 2}, 2), new int[]{0, 3}) : "All duplicates";
        assert Arrays.equals(searchRangeOptimal(new int[]{}, 0), new int[]{-1, -1}) : "Empty array";
        assert Arrays.equals(searchRangeOptimal(null, 0), new int[]{-1, -1}) : "Null array";

        System.out.println("Execution completed successfully for FindFirstAndLastPosition.");
    }
}
