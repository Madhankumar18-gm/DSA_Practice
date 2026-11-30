package Day29_SegmentTreesAndHardDSA;

public class RangeMinimumQuerySparseTable {

    public static int queryNaive(int[] arr, int l, int r) {
        int min = Integer.MAX_VALUE;
        for (int i = l; i <= r; i++) min = Math.min(min, arr[i]);
        return min;
    }

    public static void main(String[] args) {
        int[] arr = {7, 2, 3, 0, 5, 10, 3, 12, 18};
        assert queryNaive(arr, 0, 4) == 0 : "Naive [0,4] failed";
    }
}
