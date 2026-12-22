/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {   
        if(head == null)   
            return null;

        Node ptr = head; 
        while(ptr != null){
            Node node = new Node(ptr.val);
            node.next = ptr.next;
            ptr.next = node;

            ptr = ptr.next.next;
        }

        ptr = head;
        while(ptr != null){
            if(ptr.random != null){
                Node newNode = ptr.next;
                newNode.random = ptr.random.next;
            }
            ptr = ptr.next.next;
        }

        ptr = head;
        Node copiedHead = ptr.next;
        
        while(ptr != null){
            Node ltr = ptr.next;
            ptr.next = ltr.next;
            if(ltr.next != null)
                ltr.next = ltr.next.next;

            ptr = ptr.next;
        }
        return copiedHead;
    }
}
