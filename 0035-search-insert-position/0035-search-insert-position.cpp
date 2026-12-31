class Solution 
{
public:
    int searchInsert(vector<int>& nums, int target) 
    {
        int a = 0;
        for(int i = 0; i < nums.size(); i++)
        {
            if(nums[i] == target)
                return i;
            else if(target > nums[i])
                a = i + 1;
        }
        return a;
    }
};