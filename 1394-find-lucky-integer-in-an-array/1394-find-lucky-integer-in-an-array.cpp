class Solution {
public:
    int findLucky(vector<int>& arr) 
    {
        int count = 1;
        // sort(arr.begin(), arr.end());
        sort(begin(arr), end(arr), greater<int>());
        for(int i = 1; i < arr.size(); i++)
        {
            if(arr[i] == arr[i - 1])
                ++count;
            else 
            {
                if(arr[i - 1] == count)
                    return count;
                
                count = 1;
            }
        }    
        return (arr.back() == count) ? count : -1;
    }
};