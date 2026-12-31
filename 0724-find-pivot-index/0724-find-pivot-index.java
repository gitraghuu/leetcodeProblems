class Solution 
{
    public int pivotIndex(int[] nums) 
    {
        int totalSum = 0;
        for(int a : nums)
            totalSum += a;

        int leftSum = 0;
        int equIdx = -1;

        for(int i = 0; i < nums.length; i++)
        {
            int rightSum = totalSum - leftSum - nums[i];
            if(leftSum == rightSum)
            {
                equIdx = i;
                break;
            }
            leftSum += nums[i];
        }    

        return equIdx;
    }
}