class Solution {
public:
    int countElements(vector<int>& nums) 
    {
        sort(nums.begin(), nums.end());
        int min = nums[0];
        int max = nums[nums.size() - 1];
        int count = 0;
        for(int i = 1; i < nums.size() - 1; i++)
        {
            if(nums[i] > min && nums[i] < max)
                count++;
        }
        return count;
    }
};
//  0   1  2  3
// [11, 7, 2, 15] -> min = 2, max = 15; count = 2
// [-3, 3, 3, 90] -> min = -3, max = 90; count = 2

// [11, 7, 2, 15] -> [2, 7, 11, 15] for(int i = 1)