/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int preIdx = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) 
    {
        int n = preorder.length;
        TreeNode root = solve(preorder, inorder, 0, n - 1, n);
        return root;    
    }
    public TreeNode solve(int pre[], int in[], int inSIdx, int inEIdx, int n)
    {
        // base case
        if(preIdx >= n || inSIdx > inEIdx)
            return null;
        
        int ele = pre[preIdx++];
        TreeNode root = new TreeNode(ele);
        int pos = findPos(in, ele, n);

        root.left = solve(pre, in, inSIdx, pos - 1, n);
        root.right = solve(pre, in, pos + 1, inEIdx, n);

        return root;
    }
    public int findPos(int arr[], int ele, int n)
    {
        for(int i = 0; i < n; i++)
        {
            if(arr[i] == ele)
                return i;
        }
        return -1;
    }
}