class Solution
{
public:
    bool canPartition(vector<int>& nums) 
    {
        int sum = 0;
        for(int a : nums)
            sum += a;
        
        if(sum % 2 == 1)
            return false;
        
        int target = sum / 2;
        
        vector <bool> dp(target + 1, false);
        // bool dp[target + 1] = {false};
        dp[0] = true;
        for(int a : nums)
        {
            for(int i = target; i >= a; i--)
            {
                dp[i] = dp[i] || dp[i - a];
                if(dp[target])
                    return true;
            }
        }
        return dp[target];
    }
};