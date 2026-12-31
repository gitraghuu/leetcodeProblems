class Solution 
{
public:
    vector<int> majorityElement(vector<int>& nums) 
    {
        int n = nums.size();
        int count1 = 0, count2 = 0, a = INT_MIN, b = INT_MIN;

        for(int i = 0; i < n; i++)
        {
            if(count1 == 0 && b != nums[i])
            {
                count1 = 1;
                a = nums[i];
            }
            else if(count2 == 0 && a != nums[i])
            {
                count2 = 1;
                b = nums[i];
            }
            else if(nums[i] == a)
                count1++;
            else if(nums[i] == b)
                count2++;
            else 
            {
                count1--;
                count2--;
            }
        }

        vector <int> ans;
        count1 = 0, count2 = 0;
        for(int i = 0; i < n; i++)
        {
            if(nums[i] == a)
                count1++;
            if(nums[i] == b)
                count2++;
        }
        int min = int(n / 3) + 1;
        if(count1 >= min)
            ans.push_back(a);
        if(count2 >= min)
            ans.push_back(b);

        
        return ans;
    }
};