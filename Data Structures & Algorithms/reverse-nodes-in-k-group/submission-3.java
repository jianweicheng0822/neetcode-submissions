/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
/*

1 2 3 4 5 6

6 5 4 3 2 1

kth group

Reverse the first k nodes in the linked list, then reverse the next k nodes, if there are fewer than k nodes left, leave the nodes they are


-1 3 2 1  4
 p
       k
    s    n

    s = 1 
    k = 3
    n = 4

    p-3 2 1- >4
    s->n
    p->n.prev
*/
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode p = dummy;
        ListNode kth = getKthGroup(p, k); // 1 2 3 
        //Leave the nodes they are
        while(kth !=null){
            ListNode startGroup = p.next;
            ListNode nextGroup = kth.next;
            
            ListNode cur = startGroup;
            ListNode prev = null;
            while(cur != nextGroup){
                ListNode temp = cur.next; // 2 3
                 cur.next = prev; // 1->null
                 prev = cur;
                 cur = temp;
            }
            //3 2 1 -》4
            startGroup.next = nextGroup;
            p.next = kth;
            p = startGroup;
            kth = getKthGroup(p,k);
            
        }
        return dummy.next;
    }
    private ListNode getKthGroup(ListNode node, int k){
        while(node!=null && k > 0){
            node = node.next;
            k--;
        }
        return node;
    }
}
