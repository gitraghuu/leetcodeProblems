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
    int count = 0;
    public int kthSmallest(TreeNode root, int k) 
    {
        return solve(root, k);
        // if(root == null)
        //     return 0;
        // Queue <TreeNode> que = new LinkedList <TreeNode>();
        // List <Integer> lst = new ArrayList <Integer> ();
        // que.add(root);
        // while(!que.isEmpty())
        // {
        //     int size = que.size();
        //     for(int i = 0; i < size; i++)
        //     {
        //         if(que.peek().left != null)
        //             que.add(que.peek().left);
        //         if(que.peek().right != null)
        //             que.add(que.peek().right);
        //         lst.add(que.peek().val);
        //             que.remove();
        //     }
        // }
        // Collections.sort(lst);
        // int size = lst.size();
        // for(int i = 0; i < k - 1; i++)
        // {
        //     lst.remove(0);
        // }
        // return lst.get(0);
    }
    int solve(TreeNode root, int k)
    {
        if(root == null)
            return -1;

        int left = solve(root.left, k);

        if(left != -1)
            return left;
        
        count++;

        if(count == k)
            return root.val;
        
        return solve(root.right, k);
    }
}