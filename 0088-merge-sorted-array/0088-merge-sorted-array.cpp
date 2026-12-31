class Solution 
{
public:
    void merge(vector<int>& nums1, int m, vector<int>& nums2, int n) 
    {
        int a = 0, b = 0, c = 0;
        vector<int> arr(m+n);
        while(a < m && b < n)
        {
            if(nums1[a] < nums2[b])
                arr[c++] = nums1[a++];
            else 
                arr[c++] = nums2[b++];
        }
        while(a < m)
            arr[c++] = nums1[a++];
        while(b < n)
            arr[c++] = nums2[b++];

        for(int i = 0; i < m+n; i++)
            nums1[i] = arr[i];
    }
};