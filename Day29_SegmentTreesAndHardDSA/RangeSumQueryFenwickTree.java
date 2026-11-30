package Day29_SegmentTreesAndHardDSA;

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
}
