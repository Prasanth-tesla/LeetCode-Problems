class Node {
    int key, val;
    Node prev, next;

    Node(int key, int val) {
        this.key = key;
        this.val = val;
        this.prev = null;
        this.next = null;
    }

    public void add(Node newNode, Node mru) {
        mru.prev.next = newNode;
        newNode.prev = mru.prev;
        newNode.next = mru;
        mru.prev = newNode;
    }

    public void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}

class LRUCache {
    int capacity;
    Node lru, mru;
    Map<Integer, Node> map = new HashMap<>();

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.lru = new Node(0, 0);
        this.mru = new Node(0, 0);
        this.lru.next = mru;
        this.mru.prev = lru;
    }
    
    public int get(int key) {
        if(map.containsKey(key)) {
            lru.remove(map.get(key));
            lru.add(map.get(key), mru);

            return map.get(key).val;
        }

        return -1;
    }
    
    public void put(int key, int val) {
        if(map.containsKey(key)) {
            Node node = map.get(key);
            node.val = val;

            lru.remove(node);
            lru.add(node, mru);
            return;
        }

        Node newNode = new Node(key, val);
        map.put(key, newNode);
        lru.add(newNode, mru);

        if(map.size() > capacity) {
            int k = lru.next.key;
            lru.remove(lru.next);
            map.remove(k);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */