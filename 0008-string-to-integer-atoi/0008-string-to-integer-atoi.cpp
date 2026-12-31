// #include <boost/algorithm/string.hpp>
// using namespace boost::algorithm;
class Solution 
{
public:
    int myAtoi(string s) 
    {
        // trim(s);
        // s.erase(std::remove(s.begin(), s.end(), ' '), s.end());
        int start = 0;
        while(start < s.length() && s[start] == ' ') 
        start++;
            s = s.substr(start);

        int sign = 1, i = 0;
        long res = 0;
        if(s.length() == 0)
            return 0;
        if(s[0] == '-')
        {
            sign = -1;
            i++;
        }
        else if(s[0] == '+')
            i++;
        
        while(i < s.length())
        {
            char ch = s[i];
            if(ch < '0' || ch > '9')
                break;
            res = (res * 10) + (ch - '0');
            if(sign * res > INT_MAX)
                return INT_MAX;
            if(sign * res < INT_MIN)
                return INT_MIN;

            i++;
        }
        return (int) (sign * res);
    }
};