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
        if (root == null) return 0;

        int left = Math.max(0, dfs(root.left, macs));
        int right = Math.max(0, dfs(root.right, macs));


        macs[0] = Math.max(macs[0], root.val + left + right); 

        return root.val + Math.max(left, right);

    }
    public int maxPathSum(TreeNode root) {
        int[] macs = {root.val};
        dfs(root, macs);
        return macs[0];
    }
}
