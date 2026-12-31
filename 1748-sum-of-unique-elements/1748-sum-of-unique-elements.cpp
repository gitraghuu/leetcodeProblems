class Solution {
public:
    int sumOfUnique(vector<int>& nums) 
    {
        int count = 1;
        int sum = 0;
        sort(nums.begin(), nums.end());
        for(int i = 1; i <= nums.size(); i++)
        {
            if(i < nums.size() && nums[i] == nums[i - 1])
                count++;
            else
            {
                if(count == 1)
                    sum = sum + nums[i - 1];

                count = 1;
            }
        }
        return sum;
    }
};

// {1, 2, 3, 2}
// {1,    2,    2,    3}
//  i-1   i
// if(nums[i] == nums[i - 1])
//      count++;
// else
//      if(count == 1)
//          sum += nums[i - 1];
//         count = 1;
