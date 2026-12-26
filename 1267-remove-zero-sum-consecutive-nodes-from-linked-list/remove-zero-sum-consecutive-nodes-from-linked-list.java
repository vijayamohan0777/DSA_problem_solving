import java.util.HashMap;
import java.util.Map;

class Solution {
    public ListNode removeZeroSumSublists(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        Map<Integer, ListNode> prefixMap = new HashMap<>();
        int prefixSum = 0;

        // Pass 1: Record the LAST node for every prefix sum
        ListNode curr = dummy;
        while (curr != null) {
            prefixSum += curr.val;
            prefixMap.put(prefixSum, curr);
            curr = curr.next;
        }

        // Pass 2: Bypass all zero-sum sublists
        prefixSum = 0;
        curr = dummy;
        while (curr != null) {
            prefixSum += curr.val;
            curr.next = prefixMap.get(prefixSum).next;
            curr = curr.next;
        }

        return dummy.next;
    }
}

