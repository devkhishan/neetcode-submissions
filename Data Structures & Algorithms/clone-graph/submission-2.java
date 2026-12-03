/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Node, Node> ogToClone = new HashMap<>();
    public Node cloneGraph(Node node) {
        if (node == null) return null;
        if (ogToClone.containsKey(node)) return ogToClone.get(node);

        Node root = new Node(node.val);
        ogToClone.put(node, root);

        for (Node nei : node.neighbors) {
            root.neighbors.add(cloneGraph(nei));
        }
        return root;
    }
}