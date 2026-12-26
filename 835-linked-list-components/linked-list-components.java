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
    public int numComponents(ListNode head, int[] nums) {
        int component=0;

        Set<Integer> set=new HashSet<>();

        ListNode curr=head;

        for(int x: nums){
            set.add(x);
        }
         
      while(curr!=null){
        if(set.contains(curr.val) && (curr.next == null||!set.contains(curr.next.val))){
            component++;
        }
        curr=curr.next;
      }
        return component;
    }
}