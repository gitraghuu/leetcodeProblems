class Solution {
public:
    int countPairs(vector<int>& nums, int k) 
    {
        int count = 0;
        int len = nums.size();
        for(int i = 0; i < len; i++)
        {
            for(int j = i + 1; j < len; j++)
            {
                if(nums[i] == nums[j] && (i * j) % k == 0)
                    count++;
            }
        }    
        return count;
    }
};
// k = 2
//  0  1  2  3  4  5  6
// [3, 1, 2, 2, 2, 1, 3] -> vector given
//           i  j
