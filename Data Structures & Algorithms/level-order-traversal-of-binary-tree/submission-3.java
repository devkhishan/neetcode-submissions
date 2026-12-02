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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) return levels;

        Queue<TreeNode> parent = new ArrayDeque<>();
        Queue<TreeNode> childrens = new ArrayDeque<>();

        levels.add(List.of(root.val));
        parent.add(root);
        
        List<Integer> level = new ArrayList<>();
        while(!parent.isEmpty()) {
            TreeNode curr = parent.poll();
            if (curr.left != null) childrens.offer(curr.left);
            if (curr.right != null) childrens.offer(curr.right); 

            if (parent.isEmpty() && !childrens.isEmpty()) {
                for (TreeNode child : childrens) {
                    level.add(child.val);
                }
                levels.add(level);
                level = new ArrayList<>();
                parent.addAll(childrens);
                childrens = new ArrayDeque<>();
            }
        }
        
        return levels;
    }
}
