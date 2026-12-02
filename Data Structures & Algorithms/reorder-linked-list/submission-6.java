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
    private ListNode reverse(ListNode head) {
        ListNode prev = null, curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    private void print(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.next;
        }
        System.out.println();
    }
    public void reorderList(ListNode head) {

        if (head == null || head.next == null) return;
        ListNode prev = head, slow = head, fast = head;

        // find the mid
        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        if (prev != null) prev.next = null;
     
        // reverse the second half
        ListNode rev = reverse(slow);

        // do the interleaving
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        ListNode curr = head;

        while (curr != null && rev != null) {
            tail.next = curr;
            curr = curr.next;
            tail = tail.next;
            
            tail.next = rev;
            rev = rev.next;
            tail = tail.next;
        }
        
        if (curr != null) tail.next = curr;
        else tail.next = rev;

    }
}
