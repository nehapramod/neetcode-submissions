class Node{
    int key, value;
    Node next, prev;
    Node(int key, int value){
        this.key = key;
        this.value = value;
    }
}

class LRUCache {
    private int capacity;
    private Node left = new Node(0,0);
    private Node right = new Node(0,0);
    private HashMap<Integer,Node> map = new HashMap<>();

    public LRUCache(int capacity) {
        this.capacity = capacity;
        left.next = right;
        right.prev = left;
    }
    
    public int get(int key) {
        Node node = map.get(key);
        if(node == null) return -1;
        remove(node);
        insert(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        Node node = map.get(key);
        if(node != null){
            node.value = value;
            remove(node);
            insert(node);
            return;
        }
        node = new Node(key, value);
        insert(node);
        map.put(key,node);

        if(capacity < map.size()){
            Node lru = left.next;
            remove(lru);
            map.remove(lru.key);
        }

    }

    private void remove(Node node){
        Node prev = node.prev;
        Node next = node.next;
        prev.next = next;
        next.prev = prev;
    }

    private void insert(Node node){
        Node prev = right.prev;
        right.prev = node;
        node.next = right;
        node.prev = prev;
        prev.next = node;
    }
}
