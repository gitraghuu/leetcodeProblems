class Solution 
{
    public boolean isPalindrome(int x) 
    {
        if(x < 0)
        {
            return false;
        }
        // int a = x, b = 0;
        // while(a != 0)
        // {
        //     int rem = a % 10;
        //     b = (b * 10) + rem;
        //     a /= 10;
        // }
        // if(b == x)
        //     return true;
        // else
        //     return false;
        String s = Integer.toString(x);
        int a = 0, b = s.length() - 1;
        for(int i = 0; i < s.length() / 2; i++)
        {
            if(s.charAt(a) != s.charAt(b))
                return false;
            a++;
            b--;
        }
        return true;
    }
}