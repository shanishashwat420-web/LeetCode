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
    public int getDecimalValue(ListNode head) {
        int count = 0;
        ListNode current = head;
 
        while (current != null) { // calculating size
            count++;
            current = current.next;
        }
        ListNode curr = head;
        int ans = 0;
        for (int i = count - 1; i >= 0; i--) {
            ans += curr.val * Math.pow(2, i);
            curr = curr.next;
        }

        return ans;
    }
}