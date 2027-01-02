class Solution 
{
    public void rotate(int[] nums, int k) 
    {
        int n = nums.length;
        k = k % n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
        // for(int i = 0; i < k; i++)
        // {
        //     int last = nums[n - 1];
        //     for(int j = n - 1; j > 0; j--)
        //         nums[j] = nums[j - 1];
        //     nums[0] = last;
        // }
    }
    void reverse(int nums[], int s, int e)
    {
        while(e > s)
        {
            nums[s] = nums[s] + nums[e] - (nums[e] = nums[s]);
            s++;
            e--;
        }
    }
}