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
    ListNode* mergeTwoLists(ListNode* list1, ListNode* list2) 
    {
        ListNode *list = new ListNode();
        ListNode *current = list;
        ListNode *current1 = list1;
        ListNode *current2 = list2;
        while(current1 != NULL && current2 != NULL)
        {
            if(current1->val <= current2->val)
            {
                current->next = current1;
                current1 = current1->next;
            }
            else 
            {
                current->next = current2;
                current2 = current2->next;
            }
            current = current->next;
        }
        current->next = (current1 == NULL) ? current2 :current1;
        return list->next;
    }
};