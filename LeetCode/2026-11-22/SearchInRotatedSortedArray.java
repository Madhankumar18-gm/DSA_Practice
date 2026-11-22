package Day21_BinarySearchAndSorting;

/**
 * LeetCode 33: Search in Rotated Sorted Array
 *
 * Complexity:
 * - Linear Scan: O(N) time, O(1) space.
 * - Modified Binary Search: O(log N) time, O(1) space.
 */
public class SearchInRotatedSortedArray {

    public static int searchNaive(int[] nums, int target) {
        if (nums == null) return -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) return i;
        }
        return -1;
    }

    public static int searchOptimal(int[] nums, int target) {
        if (nums == null || nums.length == 0) return -1;
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums1 = {4, 5, 6, 7, 0, 1, 2};
        assert searchNaive(nums1, 0) == 4 : "Naive failed";
        assert searchOptimal(nums1, 0) == 4 : "Optimal failed target 0";
        assert searchOptimal(nums1, 3) == -1 : "Optimal failed missing";
        assert searchOptimal(new int[]{5, 1, 3}, 5) == 0 : "Pivot left failed";
        assert searchOptimal(new int[]{1}, 0) == -1 : "Single missing";
        assert searchOptimal(new int[]{1}, 1) == 0 : "Single found";
        assert searchOptimal(null, 5) == -1 : "Null input";

        System.out.println("Execution completed successfully for SearchInRotatedSortedArray.");
    }
}
