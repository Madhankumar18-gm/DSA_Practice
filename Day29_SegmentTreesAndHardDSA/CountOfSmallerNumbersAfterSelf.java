package Day29_SegmentTreesAndHardDSA;

import java.util.*;

/**
 * LeetCode 315: Count of Smaller Numbers After Self
 *
 * Complexity:
 * - Brute Force Double Loop: O(N^2) time, O(1) space.
 * - Merge Sort with Index Tracking: O(N log N) time, O(N) space.
 */
public class CountOfSmallerNumbersAfterSelf {

    public static List<Integer> countSmallerNaive(int[] nums) {
        List<Integer> res = new ArrayList<>();
        if (nums == null) return res;
        for (int i = 0; i < nums.length; i++) {
            int cnt = 0;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[i]) cnt++;
            }
            res.add(cnt);
        }
        return res;
    }

    public static List<Integer> countSmallerMergeSort(int[] nums) {
        List<Integer> res = new ArrayList<>();
        if (nums == null || nums.length == 0) return res;
        int n = nums.length;
        int[] counts = new int[n];
        int[] indices = new int[n];
        int[] tempIdx = new int[n];
        for (int i = 0; i < n; i++) indices[i] = i;
        mergeSort(nums, indices, tempIdx, counts, 0, n - 1);
        for (int c : counts) res.add(c);
        return res;
    }

    private static void mergeSort(int[] nums, int[] idx, int[] tmp, int[] counts, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(nums, idx, tmp, counts, left, mid);
        mergeSort(nums, idx, tmp, counts, mid + 1, right);
        int i = left, j = mid + 1, k = left, rightSmaller = 0;
        while (i <= mid && j <= right) {
            if (nums[idx[j]] < nums[idx[i]]) {
                rightSmaller++;
                tmp[k++] = idx[j++];
            } else {
                counts[idx[i]] += rightSmaller;
                tmp[k++] = idx[i++];
            }
        }
        while (i <= mid) {
            counts[idx[i]] += rightSmaller;
            tmp[k++] = idx[i++];
        }
        while (j <= right) tmp[k++] = idx[j++];
        System.arraycopy(tmp, left, idx, left, right - left + 1);
    }

    public static void main(String[] args) {
        assert Arrays.asList(2, 1, 1, 0).equals(countSmallerNaive(new int[]{5, 2, 6, 1})) : "Naive failed";
        assert Arrays.asList(2, 1, 1, 0).equals(countSmallerMergeSort(new int[]{5, 2, 6, 1})) : "MergeSort failed";
        assert Arrays.asList(0, 0).equals(countSmallerMergeSort(new int[]{-1, -1})) : "Duplicates";

        System.out.println("Execution completed successfully for CountOfSmallerNumbersAfterSelf.");
    }
}
