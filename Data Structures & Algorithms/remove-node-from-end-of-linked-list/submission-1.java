
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        int count = 0;
        ListNode fast = head;

        // Count total number of nodes
        while (fast != null) {
            count++;
            fast = fast.next;
        }

        // If we need to remove the head
        if (count == n) {
            return head.next;
        }

        // Find the node before the one to be deleted
        ListNode dummy = head;

        for (int i = 0; i < count - n - 1; i++) {
            dummy = dummy.next;
        }

        dummy.next = dummy.next.next;

        return head;
    }
}
