package Day21_BinarySearchAndSorting;

public class SearchInRotatedSortedArray {

    public static int searchNaive(int[] nums, int target) {
        if (nums == null) return -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums1 = {4, 5, 6, 7, 0, 1, 2};
        assert searchNaive(nums1, 0) == 4 : "Naive failed";
    }
}
