class Solution {
public:
    vector<bool> kidsWithCandies(vector<int>& candies, int extraCandies) 
    {
        vector <bool> v;
        int max = 0;
        // int a = 0;
        for(int i = 0; i < candies.size(); i++)
        {
            if(candies[i] > max)
                max = candies[i];
        }
        for(int i = 0; i < candies.size(); i++)
        {
            int sum = candies[i] + extraCandies;
            if(sum >= max)
                v.push_back(true);
            else    
                v.push_back(false);

            // max = sum; 
        }    
        return v;
    }
};