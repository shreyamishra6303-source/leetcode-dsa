class LRUCache {
    class Node {
    int key;
    int val;
    Node prev;
    Node next;

    Node() {}

    Node(int key, int val) {
        this.key = key;
        this.val = val;
    }
}
    HashMap<Integer,Node>map=new HashMap<>();
    int capacity;
    Node head,tail;

    public LRUCache(int capacity) {
        head = new Node();
        tail = new Node();
        this.capacity=capacity;
        
        head.next=tail;
        tail.prev=head;
        
    }
    
    public int get(int key) {
        if(map.containsKey(key))
        {
            Node temp=map.get(key);
       
          temp.prev.next=temp.next;
          temp.next.prev=temp.prev;
          temp.next=head.next;
          temp.prev=head;
          head.next=temp;
          temp.next.prev=temp;
          
          return temp.val;
        }
        else
        return -1;

        
    }
    
    public void put(int key, int value) {
        if(capacity==0)
        return;
        if(map.containsKey(key))
        {
            Node temp=map.get(key);
            
            temp.val=value;
            temp.prev.next=temp.next;
            temp.next.prev=temp.prev;
             temp.next=head.next;
            temp.prev=head;
            head.next=temp;
            temp.next.prev=temp;
            
        }
        else if(map.size()==capacity)
        {
           
                Node curr=tail.prev;
                map.remove(curr.key);
                Node before=curr.prev;
                Node after=curr.next;
                before.next=after;
                after.prev=before;
            
            
            Node temp=new Node(key,value);
          
            temp.next=head.next;
            temp.prev=head;
            head.next=temp;
            temp.next.prev=temp;
            map.put(key,temp);

        }
        else
        {
            Node temp=new Node();
            temp.val=value;
            temp.key=key;
            temp.next=head.next;
            temp.prev=head;
            head.next=temp;
            temp.next.prev=temp;
            map.put(key,temp);
        }

        
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */