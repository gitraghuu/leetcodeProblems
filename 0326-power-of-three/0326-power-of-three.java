class Solution {
    public boolean isPowerOfThree(int n) 
    {
         long a = 1;
        while(a <= n)
        {
            if(a == n)
                return true;
            a *= 3;
        }    
        return false;    
    }
}