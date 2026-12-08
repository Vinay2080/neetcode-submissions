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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head == null){
            return null;
        }
        ListNode front = head;
        int count = 0;
        while(count != n && front.next != null){
            front = front.next;
            count++;
        }
        if (count != n){
            return null;
        }
        ListNode current = head;
        while(front.next != null){
            current = current.next;
            front = front.next;
        }
        current.next = current.next.next; 
        return head;

    }
}
