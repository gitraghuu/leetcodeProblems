class Solution {
    public void nextPermutation(int[] nums) 
    {
        int a = -1;
        for(int i = nums.length - 2; i >= 0; i--)
        {
            if(nums[i] < nums[i + 1])
            {
                a = i;
                break;
            }
        }    
        if(a != -1)
        {
            int b = nums[nums.length - 1];
            for(int i = nums.length - 1; i >= 0; i--)
            {
                if(nums[i] > nums[a])
                {
                    b = i;
                    break;
                }
            }
            nums[a] = nums[a] + nums[b] - (nums[b] = nums[a]);
        }
        nums = reverse(nums, a + 1, nums.length - 1);

    }
    public int [] reverse(int nums[], int a, int b)
    {
        while(a < b)
        {
            nums[a] = nums[a] + nums[b] - (nums[b] = nums[a]);
            a++;
            b--;
        }    
        return nums;

    }
}