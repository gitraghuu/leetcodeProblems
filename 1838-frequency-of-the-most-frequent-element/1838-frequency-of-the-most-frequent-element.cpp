class Solution 
{
public:
    int maxFrequency(vector<int>& nums, int k) 
    {
        sort(nums.begin(), nums.end());
        int left = 0;
        int right = 0;
        long res = 0;
        long total = 0;

        while(right < nums.size())
        {
            total += nums[right];

            while(nums[right] * (long) (right - left + 1) > total + k)
            {
                total -= nums[left];
                left ++;
            }
            res = max(res, (long)(right - left + 1));
            right ++;
        }    

        return (int) (res);
    }
};