class Solution 
{
public:
    string largestNumber(vector<int>& nums) 
    {
        vector<string> arr;
        for(int a : nums)
            arr.push_back(to_string(a));

        sort(arr.begin(), arr.end(), [](const string &a, const string &b)
        {
            return (b + a) < (a + b);    
        });

        if(arr[0] == "0")
            return "0";
        
        string res;
        for(const string &a : arr)
            res += a;

        return res;
    }
};