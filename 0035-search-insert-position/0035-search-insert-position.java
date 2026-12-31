class Solution {
    public int searchInsert(int[] nums, int target) 
    {
        int left = 0;
        int right = nums.length - 1;
        while(left <= right)
        {
            int mid = (left + right) / 2;
            if(nums[mid] == target)
                return mid;
            else if(nums[mid] > target)
                right = mid - 1;
            else
                left = mid + 1;
        }
        return left;
    }
}
// target = 2
// 0  1  2 3
// 1  3  5 6
//    l   
// r
// mid