class Solution 
{
    public int maxProduct(int[] nums) 
    {
        int a = nums[0], b = nums[0], res = nums[0];
        for(int i = 1; i < nums.length; i++)
        {
            int temp = Math.max(nums[i], Math.max(a * nums[i], b * nums[i]));
            b = Math.min(nums[i], Math.min(a * nums[i], b * nums[i]));
            a = temp;

            res = Math.max(res, a);
        }
        return res;
    }
}