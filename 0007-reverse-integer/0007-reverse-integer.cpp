class Solution 
{
public:
    int reverse(int temp)
    {
    //     int rev = 0;
    //     while(x != 0)
    //     {
    //         int rem = x % 10;
    //         if(rev > INT_MAX / 10 || rev <INT_MIN / 10)
    //             return 0;
    //         rev = (rev * 10) + rem;
    //         x /= 10;
    //     }
    //     return rev;
        int rev = 0;
        // int temp = x;
        while(temp != 0)
        {
            int rem = temp % 10;
            if(rev > INT_MAX / 10 || rev < INT_MIN / 10)
                return 0;
            rev = rev * 10 + rem;
            temp /= 10;
        }
        return rev;
    }
};