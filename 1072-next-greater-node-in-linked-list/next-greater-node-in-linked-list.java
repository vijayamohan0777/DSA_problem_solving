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

    int larger(int[] arr,int left,int n){
        int large=arr[left];

        for(int i=left;i<n;i++){
            if(large < arr[i]){
                large=arr[i];
                break;
            }
        }
        if (large == arr[left]){
            return 0;
        } 
        return large;
    }
    public int[] nextLargerNodes(ListNode head) {
        int size=0;
        ListNode t=head;
         while(t!=null){
            size++;
            t=t.next;
         }
        int[] ans=new int[size];
        int[] arr=new int[size];

       t=head;
       int j=0;
        while(t!=null){
           arr[j++]=t.val;
           t=t.next;
        }
       

       for(int i=0;i<size;i++){
           ans[i]=larger(arr,i,size);
       }
       return ans;
    }
}