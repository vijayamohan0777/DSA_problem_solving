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
// class Solution {

//     void rotate(int[] arr,int left,int right){
//         while(left<right){
//             int temp=arr[left];
//             arr[left]=arr[right];
//             arr[right]=temp;
//             left++;
//             right--;
//         }
//     }
//     public ListNode rotateRight(ListNode head, int k) {
//         if(head==null){
//             return head;
//         }
          
          
//         ListNode t=head;
//         int size=0;
//         while(t!=null){
//           size++;
//           t=t.next;
//         }

//         k=k%size;
//         int [] arr=new int [size];
//         t=head;
//         int i=0;
//         while(t!=null){
//            arr[i++]=t.val;
//            t=t.next;
//         }

//         rotate(arr,0,size-1);
//         rotate(arr,0,k-1);
//         rotate(arr,k,size-1);
         
//          ListNode temp=null;
//         for(int x:arr){
//             if(temp==null){
//                 head=new ListNode(x);
//                 temp=head;
//             }else{
//             ListNode nn=new ListNode(x);
//             temp.next=nn;
//             temp=nn;
//             }
//         }
//         return head;
//     }
// }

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
    public ListNode rotateRight(ListNode head, int k) {

        if(head == null){
            return head;
        }
        int n=0;
        ListNode t=new ListNode();
        t=head;
        while(t!=null){
            n++;
            t=t.next;
        }
         
         k=k%n;
        if(k==0){
            return head;
        }
         ListNode c= head;
       for(int i=0;i<n-k-1;i++){ //n-k-1  is important beacause at n-k new head is exist
             c=c.next;
       } 

       ListNode p=c.next;
       ListNode newhead=p;
        c.next=null;
       while(p.next!=null){
        p=p.next;
       } 

       p.next=head;

       return newhead;
    }
}  