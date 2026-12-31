class Solution 
{
public:
    vector<int> findDuplicates(vector<int>& nums) 
    {
        vector<int> result;

        // for(int i = 0; i < nums.size(); i++)
        // {
        //     int count = 0;
        //     for(int j = i + 1; j < nums.size(); j++)
        //     {
        //         if(nums[i] == nums[j])
        //             count += 2;
        //     }
        //     if(count == 2)
        //         result.push_back(nums[i]);
        // }

        map<int, int> mp;

        for(int i = 0; i < nums.size(); i++)
        {
            mp[nums[i]]++;

            if(mp[nums[i]] == 2)
                result.push_back(nums[i]);
        }    

        return result;
    }
};