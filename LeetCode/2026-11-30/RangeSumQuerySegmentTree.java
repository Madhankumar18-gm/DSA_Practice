package Day29_SegmentTreesAndHardDSA;

/**
 * Iterative & Recursive Segment Tree for Range Sum Queries and Point Updates
 *
 * Complexity:
 * - Build Tree: O(N) time, O(2N) / O(4N) space.
 * - Point Update & Range Sum Query: O(log N) time.
 */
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

    public static class IterativeSegmentTree {
        private final int[] tree;
        private final int n;

        public IterativeSegmentTree(int[] nums) {
            n = nums.length;
            tree = new int[2 * n];
            System.arraycopy(nums, 0, tree, n, n);
            for (int i = n - 1; i > 0; i--) {
                tree[i] = tree[2 * i] + tree[2 * i + 1];
            }
        }

        public void update(int idx, int val) {
            idx += n;
            tree[idx] = val;
            while (idx > 1) {
                idx /= 2;
                tree[idx] = tree[2 * idx] + tree[2 * idx + 1];
            }
        }

        public int query(int l, int r) {
            int sum = 0;
            for (l += n, r += n; l <= r; l /= 2, r /= 2) {
                if ((l & 1) == 1) sum += tree[l++];
                if ((r & 1) == 0) sum += tree[r--];
            }
            return sum;
        }
    }

    public static void main(String[] args) {
        RecursiveSegmentTree rst = new RecursiveSegmentTree(new int[]{2, 4, 6, 8, 10});
        assert rst.query(1, 3) == 18 : "Recursive range [1,3] failed";
        rst.update(2, 10);
        assert rst.query(1, 3) == 22 : "Recursive updated range failed";
        IterativeSegmentTree ist = new IterativeSegmentTree(new int[]{2, 4, 6, 8, 10});
        assert ist.query(0, 4) == 30 : "Iterative full range failed";
        ist.update(2, 10);
        assert ist.query(1, 3) == 22 : "Iterative updated range failed";
        IterativeSegmentTree single = new IterativeSegmentTree(new int[]{99});
        assert single.query(0, 0) == 99 : "Single element query";

        System.out.println("Execution completed successfully for RangeSumQuerySegmentTree.");
    }
}
