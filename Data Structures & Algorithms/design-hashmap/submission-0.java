class Node {
    int key, val;
    Node next;
    public Node(int key, int val){
        this.key = key;
        this.val = val;
    }
}

private static final int SIZE = 1000;

class MyHashMap {
    private Node[] arr;

    public MyHashMap() {
        arr = new Node[SIZE];
        for(int i=0; i<SIZE; i++){
            arr[i] = new Node(-1,-1);
        }
    }

    private int hash(int key){
        return key % SIZE;
    }
    
    public void put(int key, int value) {
        int index = hash(key);
        Node curr = arr[index];
        while(curr.next != null){
            if(curr.next.key == key){
                curr.next.val = value;
                return;
            }
            curr = curr.next;
        }
        curr.next = new Node(key,value);

    }
    
    public int get(int key) {
        int index = hash(key);
        Node curr = arr[index];
        while(curr.next != null){
            if(curr.next.key == key){
                return curr.next.val;
            }
            curr = curr.next;
        }
        return -1;
    }
    
    public void remove(int key) {
        int index = hash(key);
        Node curr = arr[index];
        while(curr.next != null){
            if(curr.next.key == key){
                curr.next = curr.next.next;
                return;
            }
            curr = curr.next;
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */