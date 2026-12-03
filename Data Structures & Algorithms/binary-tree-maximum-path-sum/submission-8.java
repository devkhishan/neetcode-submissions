/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    private int dfs(TreeNode root, int[] macs) {
        if (root == null) return (int) -1001;

        int left = dfs(root.left, macs);
        int right = dfs(root.right, macs);

        int rlr = Math.max(root.val, Math.max(left, right));
        int rwlr = Math.max(root.val + left, root.val + right);
        int tot = Math.max(root.val + left + right, Math.max(rlr, rwlr));

        macs[0] = Math.max(macs[0], tot); 

        return Math.max(root.val, root.val + Math.max(left, right));

    }
    public int maxPathSum(TreeNode root) {
        int[] macs = new int[1];
        macs[0] = -1001;
        dfs(root, macs);
        return macs[0];
    }
}
