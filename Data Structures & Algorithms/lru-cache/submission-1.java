class LRUCache {
    class Node {
        int key;
        int val;
        Node prev;
        Node next;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    Node head, tail;
    int capacity;
    Map<Integer, Node> map;
    
    public LRUCache(int capacity) {
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
        this.capacity = capacity;
        map = new HashMap<>();
    }

    // helper methods 
    private void delete(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToFirst(Node node) {
        Node first = head;
        Node second = first.next;

        node.prev = first;
        node.next = second;

        first.next = second.prev = node;
    }

    private void moveToFirst(Node node) {
        delete(node);
        addToFirst(node);
    }
    
    public int get(int key) {
        Node node = map.get(key);
        if (node == null) return -1;
        moveToFirst(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.val = value;
            moveToFirst(node);
        } else {
            Node node = new Node(key, value);
            if (map.size() == capacity) {
                map.remove(tail.prev.key);
                delete(tail.prev);
            }
            addToFirst(node);
            map.put(key, node);
        }
    }
}
