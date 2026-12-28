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
    ListNode reverse(ListNode head){
        if(head == null || head.next == null) return head;

        ListNode last = reverse(head.next);
        head.next.next = head;
        head.next = null;
        return last;
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(-1);

        dummy.next = reverse(head);
        ListNode temp = dummy;
        while(n -1 > 0 && temp != null){
            temp = temp.next;
            n--;
        }
        if(temp == null) return reverse(dummy.next);
        temp.next = temp.next.next;
        return reverse(dummy.next);
    }
}
