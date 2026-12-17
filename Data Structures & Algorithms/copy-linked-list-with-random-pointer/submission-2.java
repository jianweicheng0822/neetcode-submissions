/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

/*


n new nodes 


*/
class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> m = new HashMap<>();
        Node cur = head;
        while(cur!= null){
            Node copy = new Node(cur.val);
            m.put(cur, copy);
            cur = cur.next;
        }
        cur = head;
        while(cur!= null){
            Node n =  m.get(cur);
            n.next = m.get(cur.next);
            n.random = m.get(cur.random);
            cur = cur.next;
        }
        return m.get(head);
    }
}
