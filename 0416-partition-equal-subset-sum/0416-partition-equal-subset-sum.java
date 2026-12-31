class Solution {
    public boolean canPartition(int[] nums) 
    {
        int sum = 0;
        for(int a : nums)
            sum += a;
        
        if(sum % 2 == 1)
            return false;

        int target = sum / 2;
        boolean dp[] = new boolean [target + 1];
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


    //     int sum = 0;
    //     for(int a : nums)
    //         sum += a;
    //     if(sum % 2 == 1)
    //         return false;
    //     int target = sum / 2;
    //     int idx = 0;
    //     return solve(idx, nums, nums.length, target);
    // }
    // public boolean solve(int idx, int arr[], int n, int target)
    // {
    //     if(idx >= n)
    //         return false;
    //     if(target == 0)
    //         return true;
    //     if(target < 0)
    //         return false;

    //     return solve(idx + 1, arr, n, target - arr[idx]) || solve(idx + 1, arr, n, target);
    }
}