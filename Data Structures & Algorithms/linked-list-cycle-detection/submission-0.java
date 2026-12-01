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
    public boolean hasCycle(ListNode head) {
        ListNode temp1 = head;
        ListNode temp2 = head;
        while(temp1 != null && temp2!=null)
        {
            temp1 = temp1.next;
            if(temp2.next != null)
            temp2 = temp2.next.next;
            else
            return false;
            if(temp1 == temp2)
            return true;
        }
        return false;
    }
}
