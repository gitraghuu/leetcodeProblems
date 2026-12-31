class Solution 
{
public:
    vector<int> searchRange(vector<int>& nums, int target)
    {
        int first = find(nums, target, true);
        int second = find(nums, target, false);
        vector<int> vect = {first, second};
        return vect;
    }
    static int find(vector <int> vect, int target, bool isFirst)
    {
        int low = 0, high = vect.size() - 1;
        int a = -1;
        while(low <= high)
        {
            int mid = (low + high) / 2;
            if(vect[mid] == target)
            {
                a = mid;
                if(isFirst)
                    high = mid - 1;
                else 
                    low = mid + 1;
            }
            else if(vect[mid] < target)
                low = mid + 1;
            else 
                high = mid - 1;
        }
        return a;
    }
};