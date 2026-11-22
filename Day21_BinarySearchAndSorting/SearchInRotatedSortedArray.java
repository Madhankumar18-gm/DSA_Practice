package Day21_BinarySearchAndSorting;

public class SearchInRotatedSortedArray {

    public static int searchNaive(int[] nums, int target) {
        if (nums == null) return -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) return i;
        }
        return -1;
    }
}
