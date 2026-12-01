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
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode l2 = slow.next;
        slow.next = null;
        ListNode prev = null;
        while (l2 != null) {
            ListNode t = l2.next;
            l2.next = prev;
            prev = l2;
            l2 = t;
        }

        l2 = prev;
        ListNode l1 = head;
        while (l2 != null) {
            ListNode t1 = l1.next;
            ListNode t2 = l2.next;

            l1.next = l2;
            l2.next = t1;
            l1 = t1;
            l2 = t2;
        }
    }
}
