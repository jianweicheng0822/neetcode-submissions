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
1 2 3 4 
4 5 9
5 7 2 5


9 2 4 5

1 2 3 

flow

1. 9+ 1 = 10  overflow

2. how to caculate from the end of the linkedlist


*/
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        //Edge case 
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        int carry = 0;
        while(l1!= null && l2!=null){
            int sum  = l1.val + l2.val + carry;
            carry = sum / 10;
            int reminder = sum % 10;
            cur.next = new ListNode(reminder);
            l1 = l1.next;
            l2 = l2.next;
            cur = cur.next;
        }
         while(l1 != null){
            int sum = l1.val + carry;
            int reminder = sum % 10;
            carry = sum /10;
            cur.next = new ListNode(reminder);
            l1 = l1.next;
            cur = cur.next;
        }
          while(l2 != null){
            int sum = l2.val + carry;
            int reminder = sum % 10;
            carry = sum /10;
            cur.next = new ListNode(reminder);
            l2 = l2.next;
            cur = cur.next;
        }
        if(carry != 0){
            cur.next = new ListNode(carry);
        }
        return dummy.next;
    }
    }

