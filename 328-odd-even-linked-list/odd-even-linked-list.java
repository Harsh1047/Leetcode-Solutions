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
    public ListNode oddEvenList(ListNode head) {
        if (head == null) return null;
        ListNode curr = head;
        ListNode temp = new ListNode(0);
        ListNode dummy = temp;
        while(curr!=null){
            temp.next = new ListNode(curr.val);
            temp = temp.next;
            if(curr.next!=null) curr = curr.next.next;
            else curr = null;
        }

        curr = head.next;
        while(curr!=null){
            temp.next = new ListNode(curr.val);
            temp = temp.next;
            if (curr.next!=null) curr = curr.next.next;
            else curr = null; 
        }
        return dummy.next;
    }
}