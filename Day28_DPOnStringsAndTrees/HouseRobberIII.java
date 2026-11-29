package Day28_DPOnStringsAndTrees;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 337: House Robber III
 *
 * Complexity:
 * - Memoized Tree Recursion: O(N) time, O(N) HashMap space.
 * - Bottom-Up Post-Order Pair [rob, skip]: O(N) time, O(H) recursion space.
 */
public class HouseRobberIII {

    public static class TreeNode {
        public int val;
        public TreeNode left, right;
        public TreeNode(int val) { this.val = val; }
        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val; this.left = left; this.right = right;
        }
    }

    public static int robMemo(TreeNode root) {
        return robHelper(root, new HashMap<>());
    }

    private static int robHelper(TreeNode node, Map<TreeNode, Integer> memo) {
        if (node == null) return 0;
        if (memo.containsKey(node)) return memo.get(node);
        int robCurr = node.val;
        if (node.left != null) robCurr += robHelper(node.left.left, memo) + robHelper(node.left.right, memo);
        if (node.right != null) robCurr += robHelper(node.right.left, memo) + robHelper(node.right.right, memo);
        int skipCurr = robHelper(node.left, memo) + robHelper(node.right, memo);
        int best = Math.max(robCurr, skipCurr);
        memo.put(node, best);
        return best;
    }

    public static int robOptimal(TreeNode root) {
        int[] res = dfsPair(root);
        return Math.max(res[0], res[1]);
    }

    // Returns [maxWhenRobbingNode, maxWhenSkippingNode]
    private static int[] dfsPair(TreeNode node) {
        if (node == null) return new int[]{0, 0};
        int[] left = dfsPair(node.left);
        int[] right = dfsPair(node.right);
        int rob = node.val + left[1] + right[1];
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[]{rob, skip};
    }

    public static void main(String[] args) {
        TreeNode root1 = new TreeNode(3,
            new TreeNode(2, null, new TreeNode(3)),
            new TreeNode(3, null, new TreeNode(1)));
        assert robMemo(root1) == 7 : "Memo failed";
        assert robOptimal(root1) == 7 : "Optimal failed";
        assert robOptimal(null) == 0 : "Null root";

        System.out.println("Execution completed successfully for HouseRobberIII.");
    }
}
