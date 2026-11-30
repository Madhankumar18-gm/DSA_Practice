package Day29_SegmentTreesAndHardDSA;

public class RangeSumQuerySegmentTree {

    public static class RecursiveSegmentTree {
        private final int[] tree;
        private final int n;

        public RecursiveSegmentTree(int[] nums) {
            n = nums.length;
            tree = new int[4 * Math.max(1, n)];
            if (n > 0) build(nums, 1, 0, n - 1);
        }

        private void build(int[] nums, int node, int start, int end) {
            if (start == end) {
                tree[node] = nums[start];
                return;
            }
            int mid = start + (end - start) / 2;
            build(nums, 2 * node, start, mid);
            build(nums, 2 * node + 1, mid + 1, end);
            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }

        public void update(int idx, int val) {
            updateHelper(1, 0, n - 1, idx, val);
        }

        private void updateHelper(int node, int start, int end, int idx, int val) {
            if (start == end) {
                tree[node] = val;
                return;
            }
            int mid = start + (end - start) / 2;
            if (idx <= mid) updateHelper(2 * node, start, mid, idx, val);
            else updateHelper(2 * node + 1, mid + 1, end, idx, val);
            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }

        public int query(int l, int r) {
            return queryHelper(1, 0, n - 1, l, r);
        }

        private int queryHelper(int node, int start, int end, int l, int r) {
            if (r < start || l > end) return 0;
            if (l <= start && end <= r) return tree[node];
            int mid = start + (end - start) / 2;
            return queryHelper(2 * node, start, mid, l, r) + queryHelper(2 * node + 1, mid + 1, end, l, r);
        }
    }

    public static void main(String[] args) {
        RecursiveSegmentTree rst = new RecursiveSegmentTree(new int[]{2, 4, 6, 8, 10});
        assert rst.query(1, 3) == 18 : "Recursive range [1,3] failed";
        rst.update(2, 10);
        assert rst.query(1, 3) == 22 : "Recursive updated range failed";
    }
}
