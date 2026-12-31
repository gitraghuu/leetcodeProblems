class Solution 
{
public:
    int maxProduct(vector<int>& nums) 
    {
        int a = nums[0], b = nums[0], res = nums[0];
        for(int i = 1; i < nums.size(); i++)
        {
            int temp = max({nums[i], a * nums[i], b * nums[i]});
            b = min({nums[i], a * nums[i], b * nums[i]});
            a = temp;

            res = max(res, a);
        }

        return res;
    }
};