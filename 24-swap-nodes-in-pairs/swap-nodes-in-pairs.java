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
    public ListNode swapPairs(ListNode head) {
        if(head == null){
            return null;
        }

        if(head.next == null){
            return head;
        }
        
        ListNode curr=head;
        ListNode adj=head.next;
        ListNode prev = null;
        head=adj;

        while(curr!=null && adj!=null){
            
            ListNode temp=adj.next;
            adj.next=curr;
            curr.next=temp;

            if(prev != null){
                prev.next=adj;
            }
             
            prev=curr; 
            curr=temp;
            adj=(curr != null)? curr.next :null;
        }
        return head;
    }
}