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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode ptr1 = l1, ptr2 = l2;
        ListNode dummy = new ListNode(0);
        ListNode ptr = dummy;

        int carry = 0, sum = 0;
        while(ptr1 != null || ptr2 != null || carry != 0){
            int v1 = (ptr1 != null) ? ptr1.val : 0;
            int v2 = (ptr2 != null) ? ptr2.val : 0;

            sum = v1 + v2 + carry;
            carry = sum / 10;
            sum = sum % 10;

            ListNode node = new ListNode(sum);
            ptr.next = node;
            ptr = ptr.next;

            ptr1 = (ptr1 != null) ? ptr1.next : null;
            ptr2 = (ptr2 != null) ? ptr2.next : null;
        }       

        return dummy.next;
    }
}
