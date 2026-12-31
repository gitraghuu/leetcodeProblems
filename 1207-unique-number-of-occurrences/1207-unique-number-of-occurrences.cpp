class Solution {
public:
    bool uniqueOccurrences(vector<int>& arr) 
    {
        sort(arr.begin(), arr.end());
        int count = 1;
        vector <int> v;
        for(int i = 1; i < arr.size(); i++)
        {
            if(arr[i] == arr[i - 1])
            {
                count++;
            }
            else 
            {
                v.push_back(count);
                count = 1;
            }
        }
        v.push_back(count);
        sort(v.begin(), v.end());
        for(int i = 1; i < v.size(); i++)
        {
            if(v[i] == v[i - 1])
                return false;
        }
        return true;
    }
};

// [1, 2]
//     i  
// [1, 1]

// [1, 2, 2, 1, 1, 3] -> [1, 1, 1, 2, 2, 3]
//                                       i
// count = 1; 
// [3, 2, 1] -> [1, 2, 2, 3]
//                     i -> return false