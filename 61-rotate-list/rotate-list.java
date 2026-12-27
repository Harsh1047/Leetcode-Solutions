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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null) return head;
        ListNode slow = head;
        ListNode fast = head;
        int len = 0;
        while(slow!=null) {
            slow = slow.next;
            len++;
        }
        slow = head;
        k%=len;
        if(k==0) return head;
        for(int i=0;i<k+1;i++) fast = fast.next;
        while(fast!=null) {
            slow = slow.next;
            fast = fast.next;
        }
        ListNode curr = slow.next;
        ListNode temp = curr;
        slow.next = null;
        while(temp.next!=null) temp = temp.next;
        temp.next = head;
        return curr;
    }
}