package Day21_BinarySearchAndSorting;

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

    public static void main(String[] args) {
        int[] a1 = {2, 4, 1, 3, 5};
        assert countInversionsNaive(a1) == 3 : "Naive inversion count should be 3";
    }
}
