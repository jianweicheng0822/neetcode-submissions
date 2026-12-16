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

class Solution {
    /*
    
    
    1 2 3 4 5  n =2
          
    size = 5
    n =2       
    */
    public ListNode removeNthFromEnd(ListNode head, int n) {
            if(head == null){
                return null;
            }
            int size = 0;
            ListNode cur = head;
            while(cur != null){
                size++;
                cur = cur.next;
            }
            if(size == n){
                return head.next;
            }
            cur = head;
           int steps =  size - n -1;
            while(cur != null && steps > 0){
                cur = cur.next;
                steps--;
            }
            cur.next = cur.next.next;
            return head;
            
    }   
}
