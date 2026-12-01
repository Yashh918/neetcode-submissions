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
    public int pairSum(ListNode head) {
        Stack<ListNode> stack = new Stack<>();
        ListNode slow = new ListNode(0, head);
        ListNode fast = new ListNode(0, head);
        
        while(fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            stack.push(slow);
        }

        slow = slow.next;

        int max = 0;
        while(slow != null){
            int sum = stack.pop().val + slow.val;
            max = Math.max(sum, max);
            slow = slow.next;
        }

        return max;
    }
}