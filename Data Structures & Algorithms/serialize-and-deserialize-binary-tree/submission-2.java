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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null) return "";

        StringBuilder res = new StringBuilder();
        res.append(root.val).append(" ");

        // level order traversal
        Deque<TreeNode> que = new ArrayDeque<>();
        que.addLast(root);

        while(!que.isEmpty()) {
            TreeNode curr = que.removeFirst();

            if (curr.left != null) {
                que.addLast(curr.left);
                res.append(curr.left.val).append(" ");
            } else {
                res.append("N ");
            }


            if (curr.right != null) {
                que.addLast(curr.right);
                res.append(curr.right.val).append(" ");
            } else {
                res.append("N ");
            }
        } 
        
        return res.toString();

    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data.isEmpty()) return null;
        String[] vals = data.split(" ");

        TreeNode root = new TreeNode(Integer.parseInt(vals[0]));
        
        Deque<TreeNode> que = new ArrayDeque<>();
        que.addLast(root);

        for(int i = 1; i < vals.length; i+=2) {
            TreeNode curr = que.removeFirst();

            if (!vals[i].equals("N")) {
                curr.left = new TreeNode(Integer.parseInt(vals[i]));
                que.addLast(curr.left);
            }

            if (!vals[i + 1].equals("N")) {
                curr.right = new TreeNode(Integer.parseInt(vals[i + 1]));
                que.addLast(curr.right);
            }
        }

        return root;
    }
}
