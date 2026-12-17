/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA==null || headB==null){
            return null;
        }

        ListNode fast=headA;
        ListNode slow=headA;
        ListNode p1=headA, p2=null;

        ListNode lastA=headA;
        while(lastA.next!=null){
            lastA=lastA.next;
        }
        lastA.next=headB;

       boolean iscycle=false;
        while(fast.next!=null && fast.next.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast==slow){
                iscycle=true;
                p2=slow;
                break;
            }
        }

        if(iscycle==true){

        while(p1!=p2){
          p1=p1.next;
          p2=p2.next;

        }
          lastA.next=null;
           return p1;
        }else{
            lastA.next=null;
            return null;
        }
    }
}