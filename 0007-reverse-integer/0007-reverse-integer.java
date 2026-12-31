class Solution 
{
    public int reverse(int x) 
    {
        int rev = 0;
        while(x != 0)
        {
            int rem = x % 10;
            if(rev > Integer.MAX_VALUE / 10 || rev < Integer.MIN_VALUE / 10)
                return 0;
            rev = (rev * 10) + rem;
            x /= 10;
        }
        return rev;
        // int a = 0;
        // try
        // {
        //     StringBuilder sb = new StringBuilder(String.valueOf(Math.abs(x)));
        //     sb.reverse();
        //     String str = sb.toString();
        //     a = Integer.parseInt(str);
        // if(x < 0)
        //     a = -a;
        // }
        // catch (NumberFormatException e)
        // {
        //     return 0;
        // }

        // return a;
    }
}