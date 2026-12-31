class Solution {
    public int removeElement(int[] nums, int val) 
    {
        int k = 0;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] != val)
            {
                nums[k++] =nums[i]; 
            }
        }
        return k;
    }
}
// val 2
// 0 1 2 3 4 5 6 7
//         k
// 0 1 3 0 4 0 4 2
//               i