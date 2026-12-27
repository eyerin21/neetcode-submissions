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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0,head);
        ListNode grpPrv = dummy;

        while(true){
            ListNode kth = getKth(grpPrv,k);
            if(kth == null)
                break;

            ListNode grpNxt = kth.next;
            
            ListNode prev = kth.next;
            ListNode ptr = grpPrv.next;

            while(ptr != grpNxt){
                ListNode nxt = ptr.next;
                ptr.next = prev;

                prev = ptr;
                ptr = nxt;
            }

            ListNode tmp = grpPrv.next;
            grpPrv.next = kth;
            grpPrv = tmp;
        }
        return dummy.next;
    }

    public ListNode getKth(ListNode node, int k){
        while(node != null && k > 0){
            node = node.next;
            k--;
        }
        return node;
    }
}
