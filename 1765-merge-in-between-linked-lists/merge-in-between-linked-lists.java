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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode before=list1;
        ListNode after=list1;

        ListNode l2end=list2;
        while(l2end.next!=null){
            l2end=l2end.next;
        }

        for(int i=1;i<a ;i++){
            before=before.next;
        }

        for(int i=0;i<=b;i++){
            after=after.next;
        }

        before.next=list2;
        l2end.next=after;

        return list1;
    }
}