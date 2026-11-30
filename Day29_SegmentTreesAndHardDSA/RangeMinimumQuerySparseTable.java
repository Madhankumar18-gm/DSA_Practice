package Day29_SegmentTreesAndHardDSA;

/**
 * Range Minimum Query using Sparse Table
 *
 * Complexity:
 * - Preprocessing Build: O(N log N) time and space.
 * - Static RMQ Query: O(1) time via overlapping power-of-two blocks.
 */
public class RangeMinimumQuerySparseTable {

    public static int queryNaive(int[] arr, int l, int r) {
        int min = Integer.MAX_VALUE;
        for (int i = l; i <= r; i++) min = Math.min(min, arr[i]);
        return min;
    }

    public static class SparseTable {
        private final int[][] st;
        private final int[] log2;

        public SparseTable(int[] arr) {
            int n = arr.length;
            log2 = new int[n + 1];
            for (int i = 2; i <= n; i++) log2[i] = log2[i / 2] + 1;
            int K = log2[n] + 1;
            st = new int[n][K];
            for (int i = 0; i < n; i++) st[i][0] = arr[i];
            for (int k = 1; k < K; k++) {
                for (int i = 0; i + (1 << k) <= n; i++) {
                    st[i][k] = Math.min(st[i][k - 1], st[i + (1 << (k - 1))][k - 1]);
                }
            }
        }

        public int queryMin(int l, int r) {
            int k = log2[r - l + 1];
            return Math.min(st[l][k], st[r - (1 << k) + 1][k]);
        }
    }

    public static void main(String[] args) {
        int[] arr = {7, 2, 3, 0, 5, 10, 3, 12, 18};
        assert queryNaive(arr, 0, 4) == 0 : "Naive [0,4] failed";
        SparseTable st = new SparseTable(arr);
        assert st.queryMin(0, 4) == 0 : "RMQ [0,4] failed";
        assert st.queryMin(4, 7) == 3 : "RMQ [4,7] failed";
        assert st.queryMin(7, 8) == 12 : "RMQ [7,8] failed";
        assert st.queryMin(1, 1) == 2 : "Single element interval";

        System.out.println("Execution completed successfully for RangeMinimumQuerySparseTable.");
    }
}
