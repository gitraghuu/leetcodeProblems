class Solution 
{
public:
    string longestPalindrome(string s) 
    {
        string res = "";
        for(int i = 0; i < s.length(); i++)
        {
            string odd = palindromeCheck(s, i, i);
            if(odd.length() > res.length())
                res = odd;
                
            string even = palindromeCheck(s, i, i + 1);
            if(even.length() > res.length())
                res = even;
        }
        return res;
    }
    string palindromeCheck(string s, int left, int right)
    {
        while(left >= 0 && right < s.length())
        {
            if(s.at(left) == s.at(right))
            {
                left --;
                right ++;
            }
            else 
                break;
        }
        return s.substr(left + 1, right - left - 1);
    }
};