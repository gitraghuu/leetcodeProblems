class Solution 
{
public:
    vector<vector<int>> combinationSum(vector<int>& candidates, int target)
    {
        vector<vector<int>> list;
        vector <int> list1;
        findCombinations(0, target, candidates, list, list1);
        return list;
    } 
    void findCombinations(int idx, int target, vector < int > & arr, vector<vector<int>> &list, vector <int> &list1)
    {
        if(idx == arr.size())
        {
            if(target == 0)
                list.push_back(list1);
            return;
        }
        if(arr[idx] <= target)
        {
            list1.push_back(arr[idx]);
            findCombinations(idx, target - arr[idx], arr, list, list1);
            list1.pop_back();
        }
        findCombinations(idx + 1, target, arr, list, list1);
    }
};