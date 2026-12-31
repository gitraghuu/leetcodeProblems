class Solution {
public:
    int findNumbers(vector<int>& nums) 
    {
        int mainCount = 0;
        for(int i = 0; i < nums.size(); i++)
        {
            int count = 0;
            int a = nums[i];
            while(a != 0)
            {
                count++;
                a /= 10;
            }
            if(count % 2 == 0)
                mainCount++;
        }
        return mainCount;
    }
};