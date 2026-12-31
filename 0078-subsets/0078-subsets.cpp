class Solution 
{
public:
    vector<vector<int>> subsets(vector<int>& nums) 
    {
        int n = nums.size();
        vector<vector<int>> list(pow(2, n));
        for(int i = 0; i < pow(2, n); i++)
        {
            for(int j = 0; j < n; j++)
            {
                if((i >> j) & 1)
                    list[i].push_back(nums[j]);
            }
        }
        return list;
    }
};