class Solution 
{
public:
    int minAddToMakeValid(string s) 
    {
        int left = 0, right = 0, result = 0;
        for(char ch : s)
        {
            if(ch == '(')
                left++;
            else 
            {
                right++;
                if(left < right)
                {
                    result++;
                    right--;
                }
            }
        }
        return result + (left - right);
    }
};