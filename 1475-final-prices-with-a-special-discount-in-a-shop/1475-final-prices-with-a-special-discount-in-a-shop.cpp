class Solution 
{
public:
    vector<int> finalPrices(vector<int>& prices) 
    {
        vector<int> arr;
        for(int i = 0; i < prices.size(); i++)
        {
            while(arr.size() && prices[arr.back()] >= prices[i])
            {
                prices[arr.back()] -= prices[i];
                arr.pop_back();
            }
            arr.push_back(i);
        }    
        return prices;
    }
};