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
                    ArrayDeque<ListNode> stack = new ArrayDeque<>();
            ListNode temp = head;
            while (temp != null) {
                stack.push(temp);
                temp = temp.next;
            }

            ListNode current = head;
            while (current != stack.peek() && current.next != stack.peek()) {
                ListNode nextFront = current.next;
                ListNode back = stack.pop();

                current.next = back;
                back.next = nextFront;

                current = nextFront;
            }
            if (stack.peek() != null) {
                stack.peek().next = null;
            }

    }
}
