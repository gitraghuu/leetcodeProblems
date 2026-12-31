class Solution 
{
    public int[] productExceptSelf(int[] nums) 
    {
        // int arr[] = new int[nums.length];
        // for(int i = 0; i < nums.length; i++)
        // {
        //     int sum = 1;
        //     for(int j = 0; j < nums.length; j++)
        //     {
        //         if(i == j)
        //             continue;
        //         else
        //             sum *= nums[j];
        //     }
        //     arr[i] = sum;
        // }    
        // return arr;
        int n = nums.length;
        int arr[] = new int[nums.length];
        int left[] = new int[nums.length];
        int right[] = new int[nums.length];
        left[0] = 1;
        for(int i = 1; i < n; i++)
            left[i] = left[i - 1] * nums[i - 1];
        
        right[n - 1] = 1;
        for(int i = n - 2; i >= 0; i--)
            right[i] = right[i + 1] * nums[i + 1];
        
        for(int i = 0; i < n; i++)
            arr[i] = left[i] * right[i];
        
        return arr;
    }
}