class Solution 
{
public:
    int pivotIndex(vector<int>& nums) 
    {
        int totalSum = 0;
        for(auto v : nums)
            totalSum += v;
        
        int leftSum = 0;
        int eqiIdx = -1;

        for(int i = 0; i < nums.size(); i++)
        {
            int rightSum = totalSum - leftSum - nums[i];
            if(leftSum == rightSum)
            {
                eqiIdx = i;
                break;
            }
            leftSum += nums[i];
        }
        return eqiIdx;
    }
};