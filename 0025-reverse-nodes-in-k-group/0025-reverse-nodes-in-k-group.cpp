/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution 
{
public:
    ListNode* reverseKGroup(ListNode* head, int k) 
    {
        int count = 0;
        ListNode *current = head;
        while(current != nullptr && count < k)
        {
            count++;
            current = current -> next;
        }
        if(count < k)
            return head;
        
        ListNode *newHead = reverse(head, current);
        head -> next = reverseKGroup(current, k);

        return newHead;
    }
    ListNode* reverse(ListNode* head, ListNode* current)
    {
        ListNode *node = head;
        ListNode *prev = nullptr;
        ListNode *next = nullptr;
        while(node != current)
        {
            next = node -> next;
            node -> next = prev;
            prev = node;
            node = next;
        }
        return prev;
    }
};