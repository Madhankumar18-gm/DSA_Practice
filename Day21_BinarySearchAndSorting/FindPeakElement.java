package Day21_BinarySearchAndSorting;

/**
 * LeetCode 162: Find Peak Element
 *
 * Complexity:
 * - Linear Scan: O(N) time, O(1) space.
 * - Slope Binary Search: O(log N) time, O(1) space.
 */
public class FindPeakElement {

    public static int findPeakNaive(int[] nums) {
        if (nums == null || nums.length == 0) return -1;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) return i;
        }
        return nums.length - 1;
    }

    public static int findPeakBinary(int[] nums) {
        if (nums == null || nums.length == 0) return -1;
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[mid + 1]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 1};
        assert findPeakNaive(a1) == 2 : "Naive peak is index 2";
        assert findPeakBinary(a1) == 2 : "Binary peak index 2";
        int[] a2 = {1, 2, 1, 3, 5, 6, 4};
        int p = findPeakBinary(a2);
        assert p == 1 || p == 5 : "Valid peak index";
        assert findPeakBinary(new int[]{10}) == 0 : "Single element";
        assert findPeakBinary(new int[]{1, 2, 3, 4}) == 3 : "Strictly increasing";
        assert findPeakBinary(null) == -1 : "Null input";

        System.out.println("Execution completed successfully for FindPeakElement.");
    }
}
