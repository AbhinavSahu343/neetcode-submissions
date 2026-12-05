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
    public ListNode mergeKLists(ListNode[] lists) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(ListNode i : lists)
        {
            while(i != null)
            {
                arr.add(i.val);
                i = i.next;
            }
        }
        Collections.sort(arr);
        ListNode ans = new ListNode();
        ListNode ans1 = ans;
        int size = arr.size();
        int i = 0;
        while(i < size)
        {
            ans.next = new ListNode(arr.get(i));
            ans = ans.next;
            i++;
        }
        return ans1.next;

    }
}
