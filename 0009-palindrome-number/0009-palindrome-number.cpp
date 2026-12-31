class Solution 
{
public:
    bool isPalindrome(int x) 
    {
        if(x < 0)
            return false;
        int temp = x;
        long rev = 0;
        while(temp != 0)
        {
            int rem = temp % 10;
            rev = rev * 10 + rem;
            temp /= 10;
        }
        return rev == x;
        // if(x < 0)
        // {
        //     return false;
        // }
        // int a = x;
        // long b = 0;
        // while(a != 0)
        // {
        //     int rem = a % 10;
        //     b = (b * 10) + rem;
        //     a /= 10;
        // }
        // return b == x;
        // if(b == x)
        //     return true;
        // else 
        //     return false;
    }
};