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
    public ListNode[] splitListToParts(ListNode head, int k) {
        // 1. Count total number of nodes
        int n = 0;
        ListNode curr = head;
        while (curr != null) {
            n++;
            curr = curr.next;
        }

        // 2. Calculate base size and how many parts get 1 extra node
        int baseSize = n / k;
        int extra = n % k;

        ListNode[] result = new ListNode[k];
        curr = head;

        // 3. Split into k parts
        for (int i = 0; i < k && curr != null; i++) {
            result[i] = curr;
            int currentPartSize = baseSize + (i < extra ? 1 : 0);

            // Move to the tail of the current part
            for (int j = 1; j < currentPartSize; j++) {
                curr = curr.next;
            }

            // Cut the connection to the next part
            ListNode nextPart = curr.next;
            curr.next = null;
            curr = nextPart;
        }

        return result;
    }
}
