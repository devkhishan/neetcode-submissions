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
    record Info(boolean isBST, int min, int max) {};
    private Info check(TreeNode root) {
        if (root == null) return new Info(true, Integer.MAX_VALUE, Integer.MIN_VALUE);

        Info left = check(root.left);
        Info right = check(root.right);

        if (!left.isBST || !right.isBST) return new Info(false, 0, 0);
        if (left.max >= root.val || right.min <= root.val) return new Info(false, 0, 0);

        return new Info(true, 
                        Math.min(root.val, left.min),
                        Math.max(root.val, right.max));
        
    }
    public boolean isValidBST(TreeNode root) {
        return check(root).isBST;
    }
}
