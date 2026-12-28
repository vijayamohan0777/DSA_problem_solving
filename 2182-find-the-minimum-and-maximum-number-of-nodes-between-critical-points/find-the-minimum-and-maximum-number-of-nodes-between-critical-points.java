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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        // int[] ans = {-1, -1};
        List<Integer> locals=new ArrayList<>();

        if(head.next.next==null){
            return new int[]{-1,-1};
        }

        ListNode prev=head;
        ListNode curr=prev.next;
        ListNode after=curr.next;
        int position=2;

        while(after !=null){
              if((curr.val > prev.val && curr.val > after.val) || (curr.val < prev.val && curr.val < after.val) ){
                locals.add(position);
              }
           
            prev=prev.next;
            curr=curr.next;
            position++;
            after=after.next;
        }

        if(locals.size() < 2){
            return new int[]{-1,-1};
        }
        
        int minDiff = Integer.MAX_VALUE;
        for (int i = 1; i < locals.size(); i++) {
            minDiff = Math.min(minDiff, locals.get(i) - locals.get(i - 1));
        }

      //  ans[0] = minDiff;
      //  ans[1] = locals.get(locals.size() - 1) - locals.get(0);
      int maxDiff=locals.get(locals.size() - 1) - locals.get(0);
        return new int[] {minDiff,maxDiff};
    }
}