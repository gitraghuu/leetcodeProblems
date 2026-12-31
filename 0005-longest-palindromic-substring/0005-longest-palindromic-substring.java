class Solution 
{
    public String longestPalindrome(String s) 
    {
        String res = "";
        for(int i = 0; i < s.length(); i++)
        {
            String odd = palindromeCheck(s, i, i);
            if(odd.length() > res.length())
                res = odd;
            String even = palindromeCheck(s, i, i + 1);
            if(even.length() > res.length())
                res = even;
        }
        return res;
    }
    public static String palindromeCheck(String s, int left, int right)
    {
        while(left >= 0 && right < s.length())
        {
            if(s.charAt(left) == s.charAt(right))
            {
                left --;
                right ++;
            }
            else 
                break;
        }
        return s.substring(left + 1, right);
    }
}