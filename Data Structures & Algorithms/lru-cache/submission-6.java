class LRUCache {
   /*
   The solution:
   1. Find a data by key fast; use a hashmap
   2.know which key used longest ago, and change the order quickly by using the double linkedlist
   
   Double LinkedList + HashMap

   Example:
   Integer, Node
   put(1, 10)    {1 ,  Node{key : 1,  val : 10}} because key is unique identifer here
   put(2, 20)    {2 , Node{key : 2 , val : 20}}    
                                                  1.head<->tail
                                                  2.head<->1<->tail
                                                  3.head<->2<->1<->tail
                                                 
   */
    class Node{
        Node prev;
        Node next;
        int key;
        int val;
        Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }
    private Node head = new Node(-1,-1);
    private Node tail = new Node(-1,-1);
    private Map<Integer, Node> map;
    private int size;
    private int total;
    public LRUCache(int capacity) {
        head.next = tail;
        tail.prev = head;
        size = 0;
        total = capacity;
        map = new HashMap<>();
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node n = map.get(key);
        remove(n);
        add(n);
        return n.val;
    }
    
    /*
    
    Update the value of key if exists, otherwise add key value pair to the cache.
    */
    public void put(int key, int value) {
        Node n = new Node(key, value);
        if(map.containsKey(key)){
             Node old = map.get(key);
             remove(old);
             add(n);
             map.put(key, n);
        }else{
            add(n);
            map.put(key,n);
            size++;
        }
       
        if(size > total){
            map.remove(tail.prev.key);
            remove(tail.prev);
            size--;
        }
        
    }
    /*
    head<->1<->tail
    add 2

    2 (n) points to the 1 (head.next) 
    1 (head.next)points to the 2
    head points to the 2
    2 points to the head

    */
    private void add(Node n){
       Node temp =  head.next;
       n.next = temp;
       n.prev = head;
       head.next =n;
       temp.prev = n;
    }
    /*
    head <->2 <->1 <-> 3 <-> tail
                        
    remove specific node()  -> 1 
    when the size > capacity, remove the least recently used node from the linkedlist.
    How to take this 1 node out of the linkedlist?
    
    Nodde next
    */
    private void remove(Node n){
           Node next = n.next; // 2
           Node prev = n.prev; // 3
           prev.next = next;
           next.prev = prev;
    }
}
