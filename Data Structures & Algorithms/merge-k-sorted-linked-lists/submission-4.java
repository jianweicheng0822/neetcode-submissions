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
Merge k sorted Linked lists
1 2 4
1 3 5
3 5
1 1 2 3 3 4 5 6
Approach:

Use PQ(min-heap to compare the node's values to offer each head node of linked lists, then if next node of each linked list is not null, we offer the next node.

pq :{


2
3
3
}
dummy : -1 -> 1 ->1->2
*/
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
           ListNode dummy = new ListNode(-1);
           ListNode cur = dummy;
           PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b) -> a.val - b.val);
           //Head of the linked list
           for(ListNode list : lists){
                if(list != null){
                    pq.offer(list);
                }
           }
           while(!pq.isEmpty()){
             ListNode small = pq.poll();
             cur.next = small;
             if(small.next !=null){
                pq.offer(small.next);
             }
             cur = cur.next;
           }
            return dummy.next;
    }
}
