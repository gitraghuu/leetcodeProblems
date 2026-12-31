class Solution 
{
public:
    int partition(vector <int> &arr, int left, int right)
    {
        int pivot = arr[left];
        int l = left + 1;
        int r = right;
        while(l <= r)
        {
            if(arr[l] < pivot && arr[r] > pivot)
            {
                int c = arr[l];
                arr[l] = arr[r];
                arr[r] = c;
                // arr[l] = arr[l] + arr[r] - (arr[r] = arr[l]);
                l++;
                r--;
            }
            if(arr[l] >= pivot)
                l++;
            if(arr[r] <= pivot)
                r--;
        }
        
        int c = arr[left];
        arr[left] = arr[r];
        arr[r] = c;
        // arr[left] = arr[left] + arr[r] - (arr[r] = arr[left]);
        return r;
    }
    int findKthLargest(vector<int>& nums, int k) 
    {
        int left = 0, right = nums.size() - 1, a;
        while(true)
        {
            int idx = partition(nums, left, right);
            if(idx == k - 1)
            {
                a = nums[idx];
                break;
            }
            if(idx < k - 1)
                left = idx + 1;
            else 
                right = idx - 1;
        }
        return a;
    }
};