class Solution {
    public boolean isPowerOfFour(int n) 
    {
         long a = 1;
        while(a <= n)
        {
            if(a == n)
                return true;
            a *= 4;
        }    
        return false;    
    }
}