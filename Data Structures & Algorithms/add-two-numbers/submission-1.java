
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode result = new ListNode();
        ListNode result1 = result;

        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {

            int num = carry;

            if (l1 != null) {
                num += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                num += l2.val;
                l2 = l2.next;
            }

            result.next = new ListNode(num % 10);

            carry = num / 10;
            result = result.next;
        }

        return result1.next;
    }
}
