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
    // private ListNode reverse(ListNode head) {
    //     ListNode prev = null;
    //     ListNode curr = head;
    //     while (curr != null) {
    //         ListNode next = curr.next;
    //         curr.next = prev;
    //         prev = curr;
    //         curr = next;
    //     }
    //     return prev;
    // }
    
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        // l1 = reverse(l1);
        // l2 = reverse(l2);

        // ListNode head=null;
        // ListNode temp=null;
        // System.out.println(l1.val +" "+l2.val);
        // int sum=0;
        // int carry=0;
        // while(l1!=null || l2!=null || carry!=0){
        //  sum=carry;
        //   if(l1!=null){
        //     sum+=l1.val;
        //     l1=l1.next;
        //   }
        //   if(l2!=null){
        //     sum+=l2.val;
        //     l2=l2.next;
        //   }
        //    carry=sum/10;
        //   ListNode nn=new ListNode(sum%10);
           
        //   if(head==null){
        //     head=nn;
        //     temp=head;
        //   }else{
        //      temp.next=nn;
        //      temp=nn;
        //   }
        // }
          
    //   return  reverse(head);

     Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        // 1. Push all digits of l1 and l2 onto stacks
        while (l1 != null) {
            s1.push(l1.val);
            l1 = l1.next;
        }
        while (l2 != null) {
            s2.push(l2.val);
            l2 = l2.next;
        }

        ListNode head = null;
        int carry = 0;

        // 2. Pop from stacks (least significant digit first) and build result in reverse
        while (!s1.isEmpty() || !s2.isEmpty() || carry != 0) {
            int sum = carry;
            if (!s1.isEmpty()) {
                sum += s1.pop();
            }
            if (!s2.isEmpty()) {
                sum += s2.pop();
            }

            carry = sum / 10;
            ListNode nn = new ListNode(sum % 10);

            // Insert new node at the front (avoids reversing result at the end!)
            nn.next = head;
            head = nn;
        }

        return head;
    
    }
}