class Solution {
public:
    string minWindow(string s, string t) 
    {
        if(s.empty() || t.empty() || s.length() < t.length())
            return "";

        vector <int> v(128, 0);

        int count = t.length();
        int start = 0;
        int end = 0;
        int minLen = INT_MAX;
        int startIdx = 0;

        for(char c : t)
            v[c]++;
        while(end < s.length())
        {
            if(v[s[end++]]-- > 0)
                count--;
            
            while(count == 0)
            {
                if(end - start < minLen)
                {
                    startIdx = start;
                    minLen = end - start;
                }
                if(v[s[start++]]++ == 0)
                    count++;
            }
        }
        return minLen == INT_MAX ? "" : s.substr(startIdx, minLen);
    }
};