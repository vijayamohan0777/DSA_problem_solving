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
    public int pairSum(ListNode head) {
        int maxtwinsum=0;
        int n=0;
        ListNode t=head;
        while(t!=null){
            n++;
            t=t.next;
        }
        t=head;
        int[] arr=new int[n];
        int j=0;
        while(t!=null){
            arr[j++]=t.val;
            t=t.next;
          }

         for(int i=0;i<=(n/2)-1;i++){
                 maxtwinsum=Math.max(maxtwinsum,arr[i]+arr[n-1-i]);
         }
         return maxtwinsum;
    }
}