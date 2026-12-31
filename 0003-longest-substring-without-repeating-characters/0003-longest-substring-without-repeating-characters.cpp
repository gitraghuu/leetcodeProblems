class Solution 
{
public:
    int lengthOfLongestSubstring(string s) 
    {
        int maxLength = 0;
        string sb;
        for(char c : s)
        {
            size_t idx = sb.find(c);
            if(idx != string::npos)
                sb.erase(0, idx + 1);
            sb += c;
            maxLength = max(maxLength, (int) sb.length());
        }
        return maxLength;
    }
};