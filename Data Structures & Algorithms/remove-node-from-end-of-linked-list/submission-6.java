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
    
    
    1  n=1 
      f 
             s        


        remove n  at the end ->   L - n  
        fast -> n      
 
    fast  - 走n 
    slow  
    */
    public ListNode removeNthFromEnd(ListNode head, int n) {
          if(head == null){
            return null;
          }
          ListNode dummy = new ListNode(-1);
          dummy.next = head;
          ListNode fast = dummy;
          ListNode slow = dummy;
          for(int i =0; i <= n; i++){
            fast = fast.next;
          }
          while(fast!= null){
             slow = slow.next;
             fast = fast.next;
          }
          slow.next = slow.next.next;
          return dummy.next;

            
    }   
}
