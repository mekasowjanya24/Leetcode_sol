class Node{
    int key,val;
    Node prev,next;
     Node(int key,int val){
        this.key=key;
        this.val=val;
       
    }
}
class LRUCache {
    Node first,last;
    Node head=null;
    Map<Integer,Node>map=new HashMap<>();
    int capacity;

    public LRUCache(int capacity) {
        first=new Node(-1,-1);
        last=new Node(-1,-1);
        this.capacity=capacity;
        first.next=last;
        last.prev=first;
        
    }
    public void insert(int key,int value){
        Node newnode=new Node(key,value);
       newnode.next= first.next;
        first.next.prev=newnode;
        first.next=newnode;
        newnode.prev=first;
        map.put(key,newnode);
       
    }
    public void delete(Node temp){
        temp.prev.next=temp.next;
        temp.next.prev=temp.prev;

    }
    public int get(int key) {
        if(!map.containsKey(key))return -1;
        int data=map.get(key).val;
        delete(map.get(key));
        insert(key,data);
        return data;
        
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key))
        delete(map.get(key));
        
        else if(map.size()==capacity){
            Node lru=last.prev;
            delete(lru);
            map.remove(lru.key);
        }
        insert(key,value);
        
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */