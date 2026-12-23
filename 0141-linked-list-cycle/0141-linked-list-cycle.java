/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */

// public class Solution {
//     public boolean hasCycle(ListNode head) {
//         if(head == null){
//             return false;
//         }
//          ListNode curr = head;
//          while(true){
//             curr =curr.next;
//             if(curr == null) return false; 
//             else return true; 
//          } 
//     }
// }


class Solution {
    public boolean hasCycle(ListNode head) {
        if(head == null) return false;
        HashSet<ListNode> set = new HashSet<>();
        ListNode curr = head;
        while(curr != null) {
            if(set.contains(curr)) {
                return true;
            }
            set.add(curr);
            curr = curr.next;
        }
        return false;
    }
}