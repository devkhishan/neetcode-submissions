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
    private int dfs(TreeNode root, boolean[] valid) {
        if (root == null) return 0;

        int left = dfs(root.left, valid);
        int right = dfs(root.right, valid);

        if (Math.abs(left - right) > 1) {
            valid[0] = false;
        }
        return 1 + Math.max(left, right);
    }
    public boolean isBalanced(TreeNode root) {
        boolean[] valid = new boolean[1];
        valid[0] = true;
        dfs(root, valid);
        return valid[0];
    }
}
