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
    public ListNode removeElements(ListNode head, int val) {
        while (head != null && head.val == val) {
            head = head.next;
        }
        ListNode prev_of_currNode = head;
        if (head == null) {
            return head;
        }
        ListNode currNode = head.next;
        while (currNode != null) {
            if (currNode.val == val) {
                prev_of_currNode.next = currNode.next;
            }
            else {
                prev_of_currNode = prev_of_currNode.next;
            }
            currNode = currNode.next;
        }
        return head;
    }
}