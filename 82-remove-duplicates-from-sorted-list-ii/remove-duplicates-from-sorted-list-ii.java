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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(-1);
        ListNode i = head;
        ListNode j = head;
        ListNode temp = dummy;
        while(i!=null){
            if(i.next == null || i.val != i.next.val){
                temp.next = i;
                temp = i;
                i = i.next;
            }
            else {
                j = i;
                while(j != null && i.val == j.val) j = j.next;
                i = j;  
                temp.next = i;
            }
        }
        return dummy.next;
    }
}