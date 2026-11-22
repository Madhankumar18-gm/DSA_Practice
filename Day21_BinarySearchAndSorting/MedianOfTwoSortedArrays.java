package Day21_BinarySearchAndSorting;

/**
 * LeetCode 4: Median of Two Sorted Arrays
 *
 * Complexity:
 * - Merge Two Arrays: O(M + N) time, O(M + N) space.
 * - Binary Search Partition on Shorter Array: O(log(min(M, N))) time, O(1) space.
 */
public class MedianOfTwoSortedArrays {

    public static double findMedianMerge(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int[] merged = new int[m + n];
        int i = 0, j = 0, k = 0;
        while (i < m && j < n) {
            merged[k++] = (nums1[i] <= nums2[j]) ? nums1[i++] : nums2[j++];
        }
        while (i < m) merged[k++] = nums1[i++];
        while (j < n) merged[k++] = nums2[j++];
        int total = m + n;
        if (total % 2 == 1) return merged[total / 2];
        return (merged[total / 2 - 1] + merged[total / 2]) / 2.0;
    }

    public static double findMedianOptimal(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) return findMedianOptimal(nums2, nums1);
        int m = nums1.length, n = nums2.length;
        int left = 0, right = m;
        int half = (m + n + 1) / 2;

        while (left <= right) {
            int i = left + (right - left) / 2;
            int j = half - i;
            int left1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int right1 = (i == m) ? Integer.MAX_VALUE : nums1[i];
            int left2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int right2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

            if (left1 <= right2 && left2 <= right1) {
                if ((m + n) % 2 == 1) {
                    return Math.max(left1, left2);
                }
                return (Math.max(left1, left2) + Math.min(right1, right2)) / 2.0;
            } else if (left1 > right2) {
                right = i - 1;
            } else {
                left = i + 1;
            }
        }
        return 0.0;
    }

    public static void main(String[] args) {
        assert Math.abs(findMedianMerge(new int[]{1, 3}, new int[]{2}) - 2.0) < 1e-9 : "Merge odd failed";
        assert Math.abs(findMedianOptimal(new int[]{1, 3}, new int[]{2}) - 2.0) < 1e-9 : "Optimal odd failed";
        assert Math.abs(findMedianOptimal(new int[]{1, 2}, new int[]{3, 4}) - 2.5) < 1e-9 : "Optimal even failed";
        assert Math.abs(findMedianOptimal(new int[]{}, new int[]{1}) - 1.0) < 1e-9 : "One empty array";
        assert Math.abs(findMedianOptimal(new int[]{0, 0}, new int[]{0, 0}) - 0.0) < 1e-9 : "All zeros";

        System.out.println("Execution completed successfully for MedianOfTwoSortedArrays.");
    }
}
