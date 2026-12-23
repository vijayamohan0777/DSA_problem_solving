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
        // t=head;
        // int[] arr=new int[n];
        // int j=0;
        // while(t!=null){
        //     arr[j++]=t.val;
        //     t=t.next;
        //   }

        //  for(int i=0;i<=(n/2)-1;i++){
        //          maxtwinsum=Math.max(maxtwinsum,arr[i]+arr[n-1-i]);
        //  }
           
           t=head;
           int k=0;
           while(k++ < (n/2)-1){
            t=t.next;
           }
          
           ListNode temp=t.next;
            //make first half seperate
            t.next=null;

           ListNode p=temp;
           ListNode rh=null;
           //reverse second half list

           while(temp!=null){
               p=temp.next;
               temp.next=rh;
               rh=temp;
               temp=p;
           }
           
           ListNode dh=head;
           while(dh !=null && rh!=null){
            maxtwinsum=Math.max(maxtwinsum,dh.val+rh.val);
            dh=dh.next;
            rh=rh.next;
           }
            
         return maxtwinsum;
    }
}