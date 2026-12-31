class Solution 
{
public:
    int i = 0;
    string decodeString(string s) 
    {
        i = 0;
        return decode(s);
    }
    string decode(string s)
    {
        string res;
        int a = 0;
        while(i < s.size())
        {
            char c = s[i];
            if(c >= '0' && c <= '9')
            {
                a = a * 10 + (c - '0');
                i++;
            }
            else if(c == '[')
            {
                i++;
                string temp = decode(s);
                for(int k = 0; k < a; k++)
                    res += temp;
                a = 0;
            }
            else if(c == ']')
            {
                i++;
                return res;
            }
            else 
            {
                res.push_back(c);
                i++;
            }
        }
        return res;
    }
};