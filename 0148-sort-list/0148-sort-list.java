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
    public ListNode sortList(ListNode head) 
    {
        if(head == null || head.next == null)
            return head;
        
        ListNode current = null;
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null )
        {
            current = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        current.next = null;

        ListNode list1 = sortList(head);
        ListNode list2 = sortList(slow);

        return mergeList(list1, list2);
    }
    public ListNode mergeList(ListNode list1, ListNode list2)
    {
        ListNode temp = new ListNode(0);
        ListNode current = temp;
        while(list1 != null && list2 != null)
        {
            if(list1.val <= list2.val)
            {
                current.next = list1;
                list1 = list1.next;
            }
            else 
            {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }
        if(list1 != null)
        {
            current.next = list1;
            list1 = list1.next;
        }
        if(list2 != null)
        {
            current.next = list2;
            list2 = list2.next;
        }
        return temp.next;
    } 
}