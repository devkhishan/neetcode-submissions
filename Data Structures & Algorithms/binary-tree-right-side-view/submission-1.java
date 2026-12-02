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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;

        Queue<TreeNode> que = new ArrayDeque<>();
        que.add(root);
        
        while (!que.isEmpty()) {
            for (int i = que.size(); i > 0; i--) {
                TreeNode curr = que.poll();
                if (i == 1) res.add(curr.val);
                if (curr.left != null) que.add(curr.left);
                if (curr.right != null) que.add(curr.right);
            }
        }

        return res;
    }
}
