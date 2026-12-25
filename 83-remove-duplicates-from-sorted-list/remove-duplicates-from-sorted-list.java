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
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) {
            return null;
        }
        // ListNode temp=head.next;

        // ListNode prev=head;
        // while(temp!=null ){
        //     while(  temp !=null &&prev.val == temp.val){
        //            temp=temp.next;
        //     }
        //     prev.next=temp;
        //     prev=temp;
        // }

        ListNode curr = head;

        while (curr != null && curr.next != null) {
            //skip duplicate
            if (curr.val == curr.next.val) {
                curr.next = curr.next.next;
            } else {
                //simply move curr to next
                curr = curr.next;
            }
        }
        return head;
    }
}