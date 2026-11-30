package Day29_SegmentTreesAndHardDSA;

/**
 * LeetCode 307: Range Sum Query - Mutable (Fenwick Tree / Binary Indexed Tree)
 *
 * Complexity:
 * - Build BIT: O(N log N) time, O(N) space.
 * - Point Update & Prefix/Range Sum Query: O(log N) time.
 */
public class RangeSumQueryFenwickTree {

    public static class NaiveArray {
        private final int[] nums;

        public NaiveArray(int[] nums) {
            this.nums = nums.clone();
        }

        public void update(int index, int val) {
            nums[index] = val;
        }

        public int sumRange(int left, int right) {
            int sum = 0;
            for (int i = left; i <= right; i++) sum += nums[i];
            return sum;
        }
    }

    public static class FenwickTree {
        private final int[] bit;
        private final int[] nums;
        private final int n;

        public FenwickTree(int[] nums) {
            this.n = nums.length;
            this.nums = new int[n];
            this.bit = new int[n + 1];
            for (int i = 0; i < n; i++) update(i, nums[i]);
        }

        public void update(int index, int val) {
            int delta = val - nums[index];
            nums[index] = val;
            for (int i = index + 1; i <= n; i += (i & -i)) {
                bit[i] += delta;
            }
        }

        private int prefixSum(int idx) {
            int sum = 0;
            for (int i = idx + 1; i > 0; i -= (i & -i)) {
                sum += bit[i];
            }
            return sum;
        }

        public int sumRange(int left, int right) {
            return prefixSum(right) - (left > 0 ? prefixSum(left - 1) : 0);
        }
    }

    public static void main(String[] args) {
        NaiveArray na = new NaiveArray(new int[]{1, 3, 5});
        assert na.sumRange(0, 2) == 9 : "Naive sum failed";
        na.update(1, 2);
        assert na.sumRange(0, 2) == 8 : "Naive updated sum failed";
        FenwickTree bit = new FenwickTree(new int[]{1, 3, 5});
        assert bit.sumRange(0, 2) == 9 : "BIT initial sum failed";
        bit.update(1, 2);
        assert bit.sumRange(0, 2) == 8 : "BIT updated sum failed";
        assert bit.sumRange(1, 2) == 7 : "BIT subrange failed";
        FenwickTree single = new FenwickTree(new int[]{42});
        assert single.sumRange(0, 0) == 42 : "Single element query";

        System.out.println("Execution completed successfully for RangeSumQueryFenwickTree.");
    }
}
