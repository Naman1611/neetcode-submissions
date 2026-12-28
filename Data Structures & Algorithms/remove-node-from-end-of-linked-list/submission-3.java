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
    int k = 0;
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        solve(dummy,n);
        return dummy.next;
        
    }
    void solve(ListNode head, int n){
        if(head == null) return;
        solve(head.next, n);
        if(k == n){
            head.next = head.next.next;
        }
        k++;
    }
}
