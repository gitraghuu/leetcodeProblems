/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution 
{
public: 
    int maxPathSum(TreeNode* root) 
    {
        int maxi[] = {INT_MIN};
        findMaxPathSum(root, maxi);
        return maxi[0];
    }
    int findMaxPathSum(TreeNode *node, int maxi[])
    {
        if(node == nullptr)
            return 0;
        int lPath = max(0, findMaxPathSum(node -> left, maxi));
        int rPath = max(0, findMaxPathSum(node -> right, maxi));

        maxi[0] = max(maxi[0], lPath + rPath + node -> val);
        return max(lPath, rPath) + node -> val;
    }
};