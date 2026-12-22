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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head.next == null && n == 1)
            return null;

        ListNode dummy = new ListNode(0,head);
        ListNode ptr = head, ltr = dummy;

        while(n > 0){
            ptr = ptr.next;
            n--;
        }

        while(ptr != null){
            ltr = ltr.next;
            ptr = ptr.next;
        }

        ltr.next = ltr.next.next;
        return dummy.next;
    }
}
