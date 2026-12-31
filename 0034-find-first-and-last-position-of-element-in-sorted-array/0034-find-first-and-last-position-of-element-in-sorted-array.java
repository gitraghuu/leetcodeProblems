class Solution {
    public int[] searchRange(int[] nums, int target) 
    {
        int first = firstOccurence(nums, target, 0, nums.length - 1);
        int last = lastOccurence(nums, target, 0, nums.length - 1);

        return new int[]{first, last};
    }
    public int firstOccurence(int nums[], int target, int left, int right)
    {
        if(left <= right)
        {
            int mid = (left + right) / 2;
            if(nums[mid] == target && (mid == 0 || nums[mid - 1] < target))
                return mid;
            else if(nums[mid] >= target)
                return firstOccurence(nums, target, left, mid - 1);
            else
                return firstOccurence(nums, target, mid + 1, right);
        }
        else
            return -1;
    } 
    public int lastOccurence(int nums[], int target, int left, int right)
    {
        if(left <= right)
        {
            int mid = (left + right) / 2;
            if(nums[mid] == target && (mid == nums.length - 1 || nums[mid + 1] > target))
                return mid;
            else if(nums[mid] > target)
                return lastOccurence(nums, target, left, mid - 1);
            else
                return lastOccurence(nums, target, mid + 1, right);
        }
        else
            return -1;
    }
}

// target = 9
// 0 1 2 3 4 5  6  7 8 9 10 11 12
// 1 1 2 3 4 4  4  5 6 7  8  8  8
//            mid r   l         