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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0,head);
        ListNode ptr = dummy, curr = head;

        int cnt = 0;
        while(cnt < left-1){
            ptr = curr;
            curr = curr.next;
            cnt++;
        }
        ListNode prev = null;
        cnt = 0;
        
        while(cnt < right-left+1){
            ListNode nxt = curr.next;
            curr.next = prev;

            prev = curr;
            curr = nxt;

            cnt++;
        }
        ptr.next.next = curr;
        ptr.next = prev;

        return dummy.next;
    }
}