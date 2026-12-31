class Solution 
{
    public int minEatingSpeed(int[] piles, int h) 
    {
        int low = 1, high = 0;
        for(int b : piles)
            high = Math.max(high, b);
        while(low < high)
        {
            int mid = (low + high) / 2;
            // int a = totHrs(piles, mid);
            if(totHrs(piles, mid, h))
                high = mid;
            else 
                low = mid + 1;
        }
        return low;
    }
    public boolean totHrs(int arr[],int k, int h)
    {
        int a = 0;
        for(int b : arr)
            a += (b + k - 1) / k;
        
        return a <= h;
    }
}