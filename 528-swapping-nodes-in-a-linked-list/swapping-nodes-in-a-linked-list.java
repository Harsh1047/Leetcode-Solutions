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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode slow = head;
        ListNode fast = head;
        ListNode curr = head;
        for(int i=0;i<k-1;i++){
            fast = fast.next;
            curr = curr.next;
        }
        fast = fast.next;
        while(fast!=null){
            fast = fast.next;
            slow = slow.next;
        }
        int temp = slow.val;
        slow.val = curr.val;
        curr.val = temp;
        return head;
    }
}