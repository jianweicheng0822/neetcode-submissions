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
/**


0 n-1 1 n-2 2 n-3 

0 1 2 3 4 5 6  
      s
            f 
              0 1 2
              6 5 4
              
0 6 1 5 2 4 3 
     
        
0 1 
1 0 

find middle point 3 
swap (4 5 6)

merge two list and add 3 


**/
class Solution {
    public void reorderList(ListNode head) {
       ListNode dummy = new ListNode(-1);
       dummy.next = head;
       ListNode slow = dummy;
       ListNode fast = dummy;
       while(fast!= null && fast.next !=null){
        slow = slow.next;
        fast = fast.next.next;
       }
       ListNode second = slow.next; // 4->5->6
       slow.next = null; // 0->1->2-> 3->null
       second = reverse(second);// 6->5->4
       //Merge two lists
       ListNode first = head;
       merge(first, second);
      
    }
    /*

    
    */
    public ListNode reverse(ListNode node){
        ListNode prev = null;
        while(node!=null){
            ListNode next = node.next; // 5->6
            node.next = prev; // 4->null
            prev = node;
            node = next;
        }
        return prev;
    }
    /*
    0 1 2 3 
    6 5 4 
    c
    fn =  1->2->3
    sn = 5->4

    0->6
    0->6->1->2->3
       
    0->6-》
    1->2-》3
    
    0
    6
    0->6
    */
    public void merge(ListNode first, ListNode second){
        
        while(second != null){
            ListNode fn = first.next;//1 2 3
            ListNode sn = second.next;//5 4 
            first.next = second; 
            second.next = fn;
            /*
            0 1 2 3 4 5 6

            first  : 0 1 2 3 
            second : 6 5 4
            fn :  1 2 3 
            sn :  5 4
            
            0->6->1
            first : 0->6->5->4
            second : 1->2->3
            */
            first = fn; 
            second = sn; 
        }
    }
}
