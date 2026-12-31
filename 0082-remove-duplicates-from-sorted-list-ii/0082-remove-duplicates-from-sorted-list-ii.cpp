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
    ListNode* deleteDuplicates(ListNode* head) 
    {
        ListNode *temp = new ListNode(0);
        temp -> next = head;
        ListNode *current = head;
        ListNode *prev = temp;

        if(head == nullptr || head -> next == nullptr)
            return head;

        while(current != nullptr)
        {
            bool found = false;
            while(current -> next != nullptr && current -> val == current->next->val)
            {
                found = true;
                current = current -> next;
            }
            if(found)
                prev -> next = current -> next;
            else 
                prev = prev -> next;
            current = current -> next;
        }
        head = temp -> next;
        return head;
    }
};