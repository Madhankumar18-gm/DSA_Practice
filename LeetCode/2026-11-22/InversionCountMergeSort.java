package Day21_BinarySearchAndSorting;

/**
 * Count Inversions in an Array (Pairs i < j with arr[i] > arr[j])
 *
 * Complexity:
 * - Brute Force Double Loop: O(N^2) time, O(1) space.
 * - Merge Sort Augmentation: O(N log N) time, O(N) auxiliary space.
 */
public class InversionCountMergeSort {

    public static long countInversionsNaive(int[] arr) {
        if (arr == null) return 0;
        long inv = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) inv++;
            }
        }
        return inv;
    }

    public static long countInversionsMergeSort(int[] arr) {
        if (arr == null || arr.length < 2) return 0;
        int[] copy = arr.clone();
        int[] temp = new int[arr.length];
        return mergeSortAndCount(copy, temp, 0, copy.length - 1);
    }

    private static long mergeSortAndCount(int[] arr, int[] temp, int left, int right) {
        if (left >= right) return 0;
        int mid = left + (right - left) / 2;
        long count = 0;
        count += mergeSortAndCount(arr, temp, left, mid);
        count += mergeSortAndCount(arr, temp, mid + 1, right);
        count += mergeAndCount(arr, temp, left, mid, right);
        return count;
    }

    private static long mergeAndCount(int[] arr, int[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        long inv = 0;
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                inv += (mid - i + 1);
            }
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];
        System.arraycopy(temp, left, arr, left, right - left + 1);
        return inv;
    }

    public static void main(String[] args) {
        int[] a1 = {2, 4, 1, 3, 5};
        assert countInversionsNaive(a1) == 3 : "Naive inversion count should be 3";
        assert countInversionsMergeSort(a1) == 3 : "MergeSort inversion count should be 3";
        assert countInversionsMergeSort(new int[]{5, 4, 3, 2, 1}) == 10 : "Reverse sorted failed";
        assert countInversionsMergeSort(new int[]{1, 2, 3, 4}) == 0 : "Already sorted = 0";
        assert countInversionsMergeSort(null) == 0 : "Null array";

        System.out.println("Execution completed successfully for InversionCountMergeSort.");
    }
}
