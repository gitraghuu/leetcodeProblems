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
class Solution 
{
    public ListNode reverseKGroup(ListNode head, int k) 
    {
        int count = 0;
        ListNode current = head;
        while(current != null && count < k)
        {
            current = current.next;
            count++;
        }
        if(count < k)
            return head;
        
        ListNode newHead = reverse(head, current);
        head.next = reverseKGroup(current, k);

        return newHead;
    }
    public ListNode reverse(ListNode head, ListNode current)
    {
        ListNode node = head;
        ListNode prev = null;
        ListNode next = null;
        while(node != current)
        {
            next = node.next;
            node.next = prev;
            prev = node;
            node = next;
        }
        return prev;
    }
}