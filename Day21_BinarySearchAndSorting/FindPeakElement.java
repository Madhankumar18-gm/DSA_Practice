package Day21_BinarySearchAndSorting;

public class FindPeakElement {

    public static int findPeakNaive(int[] nums) {
        if (nums == null || nums.length == 0) return -1;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) return i;
        }
        return nums.length - 1;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 1};
        assert findPeakNaive(a1) == 2 : "Naive peak is index 2";
    }
}
