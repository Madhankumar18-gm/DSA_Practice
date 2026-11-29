package Day28_DPOnStringsAndTrees;

/**
 * LeetCode 124: Binary Tree Maximum Path Sum
 *
 * Complexity:
 * - Single-Pass Post-Order Branch Gain DP: O(N) time, O(H) stack space.
 */
public class BinaryTreeMaximumPathSum {

    public static class TreeNode {
        public int val;
        public TreeNode left, right;
        public TreeNode(int val) { this.val = val; }
        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val; this.left = left; this.right = right;
        }
    }

    public static int maxPathSumAllRoots(TreeNode root) {
        if (root == null) return 0;
        int[] max = {Integer.MIN_VALUE};
        visitAll(root, max);
        return max[0];
    }

    private static void visitAll(TreeNode node, int[] max) {
        if (node == null) return;
        int left = Math.max(0, maxDownGain(node.left));
        int right = Math.max(0, maxDownGain(node.right));
        max[0] = Math.max(max[0], node.val + left + right);
        visitAll(node.left, max);
        visitAll(node.right, max);
    }

    private static int maxDownGain(TreeNode node) {
        if (node == null) return 0;
        return node.val + Math.max(0, Math.max(maxDownGain(node.left), maxDownGain(node.right)));
    }

    public static int maxPathSumOptimal(TreeNode root) {
        if (root == null) return 0;
        int[] globalMax = {Integer.MIN_VALUE};
        postOrderGain(root, globalMax);
        return globalMax[0];
    }

    private static int postOrderGain(TreeNode node, int[] globalMax) {
        if (node == null) return 0;
        int left = Math.max(0, postOrderGain(node.left, globalMax));
        int right = Math.max(0, postOrderGain(node.right, globalMax));
        globalMax[0] = Math.max(globalMax[0], node.val + left + right);
        return node.val + Math.max(left, right);
    }

    public static void main(String[] args) {
        TreeNode r1 = new TreeNode(-10, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        assert maxPathSumAllRoots(r1) == 42 : "AllRoots failed";
        assert maxPathSumOptimal(r1) == 42 : "Optimal failed";
        assert maxPathSumOptimal(new TreeNode(-3)) == -3 : "Single negative node";

        System.out.println("Execution completed successfully for BinaryTreeMaximumPathSum.");
    }
}
