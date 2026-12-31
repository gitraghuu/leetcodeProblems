class Solution 
{
public:
    vector<vector<int>> threeSum(vector<int>& nums) 
    {
        // sort(nums.begin(), nums.end());
        // set <vector<int>> list;
        // for(int i = 0; i < nums.size() - 2; i++)
        // {
        //     for(int j = i + 1; j < nums.size() - 1; j++)
        //     {
        //         for(int k = j + 1; k < nums.size(); k++)
        //         {
        //             if(nums[i] + nums[j] + nums[k] == 0)
        //                 list.insert({nums[i], nums[j], nums[k]});
        //         }
        //     }
        // }
        // vector<vector<int>> res(list.begin(), list.end());
        // return res;  

        sort(nums.begin(), nums.end());
        vector<vector<int>> list;
        for(int i = 0; i < nums.size() - 2; i++)
        {
            if(i > 0 && nums[i] == nums[i - 1])
                continue;
            int left = i + 1;
            int right = nums.size() - 1;
            while(left < right)
            {
                if((nums[i] + nums [left] + nums[right]) == 0)
                {
                    list.push_back({nums[i], nums[left], nums[right]});
                    while(left < right && nums[left] == nums[left + 1])
                        left++;
                    while(left < right && nums[right] == nums[right - 1])
                        right--;

                    left++;
                    right--;
                }
                else if((nums[i] + nums[left] + nums[right]) < 0)
                    left++;
                else 
                    right--;
            }
        }
        return list;
    }
};