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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) 
    {
        List <List <Integer>> result = new ArrayList <List <Integer>>();

        if(root == null)
            return result;

        boolean flag = true;
        Queue <TreeNode> que = new LinkedList <TreeNode>();
        que.add(root);

        while(!que.isEmpty())
        {
            int size = que.size();
            int arr[] = new int[size];

            for(int i = 0; i < size; i++)
            {
                TreeNode node = que.peek();
                que.remove();

                int idx = flag ? i : size - 1 - i;

                arr[idx] = node.val;

                if(node.left != null)
                    que.add(node.left);
                if(node.right != null)
                    que.add(node.right);
            }
            flag = !flag;
            List <Integer> temp = new ArrayList <Integer>();
            for(var a : arr)
                temp.add(a);
            
            result.add(temp);
        }
    return result;
    }
}