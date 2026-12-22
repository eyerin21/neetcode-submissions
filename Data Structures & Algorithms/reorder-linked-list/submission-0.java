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
    public void reorderList(ListNode head) {
        ListNode slow = head, fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode second = slow.next;
        ListNode prev = null;
        slow.next = null;
        ListNode ptr = slow,nxt = null;

        while(second != null){
            nxt = second.next;
            second.next = prev;

            prev = second;
            second = nxt;
        }

        ListNode ptr1 = head, ptr2 = prev;

        while(ptr2 != null){
            ListNode tmp1 = ptr1.next;
            ListNode tmp2 = ptr2.next;

            ptr1.next = ptr2;
            ptr2.next = tmp1;
            ptr1 = tmp1;
            ptr2 = tmp2;            
        }

    }
}
