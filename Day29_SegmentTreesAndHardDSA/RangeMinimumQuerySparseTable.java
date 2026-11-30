package Day29_SegmentTreesAndHardDSA;

public class RangeMinimumQuerySparseTable {

    public static int queryNaive(int[] arr, int l, int r) {
        int min = Integer.MAX_VALUE;
        for (int i = l; i <= r; i++) min = Math.min(min, arr[i]);
        return min;
    }
}
