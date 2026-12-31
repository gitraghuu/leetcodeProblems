class Solution 
{
public:
    int minSubArrayLen(int target, vector<int>& nums) 
    {
        int count = INT_MAX;
        int left = 0;
        int currSum = 0;
        for(int right = 0; right < nums.size(); right++)
        {
            currSum += nums[right];
            while(currSum >= target)
            {
                count = min(count, right - left + 1);
                currSum -= nums[left];
                left++;
            }
        }   
        return count == INT_MAX ? 0 : count;
    }
};