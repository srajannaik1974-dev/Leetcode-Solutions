class Node{
    int key;
    int val;
    Node next;
    Node prev;

    Node(int key,int val){
        this.key=key;
        this.val=val;
    }
}





class LRUCache {
    HashMap<Integer,Node> map;
    int capacity;
    Node head;
    Node tail;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        map=new HashMap<>();
        head=new Node(-1,-1);
        tail=new Node(-1,-1);
        head.next=tail;
        tail.prev=head;
    }
    public void deleteNode(Node node){
        Node prevNode=node.prev;
        Node nextNode=node.next;
        prevNode.next=nextNode;
        nextNode.prev=prevNode;
    }
    public void insertafterhead(Node node){
        Node firstNode=head.next;
        head.next=node;
        node.prev=head;
        node.next=firstNode;
        firstNode.prev=node;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }else{
            Node node=map.get(key);
            deleteNode(node);
            insertafterhead(node);
            return node.val;
        }
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.val=value;
            deleteNode(node);
            insertafterhead(node);
            
        }else{
            if(map.size()==capacity){
                Node node=tail.prev;
                deleteNode(node);
                map.remove(node.key);
            }
            Node node1=new Node(key,value);
            map.put(key,node1);
            insertafterhead(node1);

        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */