class Solution 
{
public:
    vector<int> twoSum(vector<int>& nums, int target) 
    {
        unordered_map<int, int> map;
        for(int i = 0; i < nums.size(); i++)
        {
            int sub = target - nums[i];
            if(map.find(sub) != map.end())
            {
                return {map[sub], i};
            }
            map[nums[i]]  = i;
        }
        return {};
        // vector <int> vect(2);
        // for(int i = 0; i < nums.size() - 1; i++)
        // {
        //     for(int j = i + 1; j < nums.size(); j++)
        //     {
        //         if(nums[i] + nums[j] == target)
        //         {
        //             vect[0] = i;
        //             vect[1] = j;
        //             break;
        //         }
        //     }
        // }    
        // return vect;
    }
};