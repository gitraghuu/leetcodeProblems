class Solution 
{
public:
    void nextPermutation(vector<int>& nums) 
    {
        int i = nums.size() - 2;
        while(i >= 0 && nums[i] >= nums[i + 1])
            i--;
        if(i >= 0)
        {
            int j = nums.size() - 1;
            while(nums[j] <= nums[i])
                j--;
            nums[j] = nums[j] + nums[i] - (nums[i] = nums[j]);
        }
        int k = i + 1;
        int l = nums.size() - 1;
        while(k < l)
        {
            nums[k] = nums[k] + nums[l] - (nums[l] = nums[k]);
            k++;
            l--;
        }
    }
};