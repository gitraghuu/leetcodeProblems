class Solution {
public:
    bool isPowerOfTwo(int n) 
    {
         long a = 1;
        while(a <= n)
        {
            if(a == n)
                return true;
            a *= 2;
        }    
        return false;    
    }
};