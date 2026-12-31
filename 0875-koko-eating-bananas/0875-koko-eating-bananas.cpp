class Solution 
{
public:
    bool totHrs(vector<int> &piles,int k, int h)
    {
        int a = 0;
        for(int b : piles)
            a += (b + k - 1) / k;
        
        return a <= h;
    } 
    int minEatingSpeed(vector<int>& piles, int h) 
    {
        int low = 1, high = 0;
        for(int a : piles)
            high = max(high, a);
        
        while(low < high)
        {
            int mid = (low + high) / 2;

            if(totHrs(piles, mid, h))  
                high = mid;
            else 
                low = mid + 1;
        }
        return low;
    }
};