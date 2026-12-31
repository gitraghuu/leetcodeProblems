class Solution 
{
    public int minSubArrayLen(int target, int[] nums) 
    {
        int count = Integer.MAX_VALUE;
        int left = 0;
        int currSum = 0;
        for(int right = 0; right < nums.length; right++)
        {
            currSum += nums[right];
            while(currSum >= target)
            {
               count = Math.min(count, right - left + 1);
               currSum -= nums[left];
               left++;
            }
            // count = (right - left + 1);
        }    

        return count == Integer.MAX_VALUE ? 0 : count;
    }
}