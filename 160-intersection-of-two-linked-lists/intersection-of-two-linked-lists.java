/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode curr1 = headA;
        int count1 = 0; int count2 = 0;
        while(curr1!=null){
            count1++;
            curr1 = curr1.next;
        }
        ListNode curr2 = headB;
        while(curr2!=null){
            count2++;
            curr2 = curr2.next;
        }
        curr1 = headA;
        curr2 = headB;
        if(count1 > count2){
            for(int i=0;i<count1-count2;i++) curr1 = curr1.next;
        }
        else{
            for(int i=0;i<count2-count1;i++) curr2 = curr2.next;
        }

        while(curr1!=curr2){
            curr1 = curr1.next;
            curr2 = curr2.next;
        }
        return curr1;
    }
}