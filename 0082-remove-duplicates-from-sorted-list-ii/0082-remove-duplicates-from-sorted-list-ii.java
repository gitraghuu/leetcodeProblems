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
    public ListNode deleteDuplicates(ListNode head) 
    {
        ListNode temp = new ListNode (0);
        temp.next = head;
        ListNode current = head;
        ListNode prev = temp;
        if(head == null || head.next == null)
            return head;
        
        while(current != null)
        {
            boolean found = false;
            while(current.next != null && current.val == current.next.val)
            {
                found = true;
                current = current.next;
            }
            if(found)
                prev.next = current.next;
            else 
                prev = prev.next;
            current = current.next;
        }
        head = temp.next;
        return head;
    }
}