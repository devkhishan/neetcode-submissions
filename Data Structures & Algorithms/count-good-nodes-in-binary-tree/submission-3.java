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
    
    private int dfs(TreeNode root, int macs) {
        if (root == null) return 0;

        int count = (root.val >= macs) ? 1 : 0;
        macs = Math.max(macs, root.val);

        int left = dfs(root.left, macs);
        int right = dfs(root.right, macs);

        return left + right + count;
    }
    public int goodNodes(TreeNode root) {
        if (root == null) return 0;
        return dfs(root, Integer.MIN_VALUE);
    }
}
