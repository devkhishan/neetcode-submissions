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
    private void reverse(ListNode left, ListNode right) {
        ListNode prev = null, curr = left;
        ListNode end = right.next;
        while (curr != end) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (k == 1) return head;

        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        ListNode left = head, right = head;

        int tk = 1;
        while (right != null) {
            right = right.next;
            tk++;
            if (right != null && tk % k == 0) {
                ListNode next = right.next;
                reverse(left, right);
                tail.next = right;
                left.next = next;
                tail = right = left;
                left = next;
            }
        }

        return dummy.next;
    }
}
