class Solution {
    public void moveZeroes(int[] nums) 
    {
        int k = 0;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] != 0)
            {
                nums[k++] = nums[i];
            }
        }
        for(int i = k; i < nums.length; i++)
        {
            nums[i] = 0;
        }
    }
}
// 0 1 2 3 4 
//        k
// 1 3 12 0 0
//          i