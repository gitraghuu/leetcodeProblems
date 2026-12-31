class Solution {
    public double findMaxAverage(int[] nums, int k) 
    {
         int winSum = 0;
         for(int i = 0; i < k; i++)
            winSum += nums[i];

        int maxSum = winSum;   
        for(int i = k; i < nums.length; i++)
        {
            winSum -= nums[i - k];
            winSum += nums[i];

            if(winSum >= maxSum)
                maxSum = winSum;
        }
        double res = (double) maxSum / k;
        return res;
    }
}

// k = 3
// 1 2 3 4 5 6 7 8