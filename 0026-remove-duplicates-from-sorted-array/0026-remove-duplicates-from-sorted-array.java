class Solution {
    public int removeDuplicates(int[] nums) 
    {
        int k = 0;
        for(int i = 1; i < nums.length; i++)
        {
            if(nums[i] != nums[i - 1])
                nums[++k] = nums[i];
        }
        return k + 1;
    }
}
// 0 1 2 3 4 5 6 7 8 9
//         k
// 0 1 2 3 4 2 2 3 3 4
//                   i

// if(arr[i] != arr[i - 1])