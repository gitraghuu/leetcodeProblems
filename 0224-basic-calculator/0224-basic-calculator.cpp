class Solution 
{
public:
    // int i = 0;
    int calculate(string s) 
    {
        stack <int> st;
        int sign = 1, num = 0, result = 0;
        for(int i = 0; i < s.length(); i++)
        {
            char ch = s[i];
            if(ch == ' ') continue; 
            if(isdigit(ch))
                num = num * 10 + (ch - '0');
            else if(ch == '+' || ch == '-')
            {
                result += sign * num;
                sign = ch == '+'? 1 : -1;
                num = 0;
            }
            else if(ch == '(')
            {
                st.push(result);
                st.push(sign);
                result = 0;
                sign = 1;
            }
            else if(ch == ')')
            {
                result += num * sign;
                num = 0;
                int a = st.top();
                st.pop();
                int b = st.top();
                st.pop();
                result = b + (a * result);
            }
        }
        if(num != 0)
            result += sign * num;
        
        return result;
        // int num = 0, sign = 1, ans = 0;
        // while(i < s.length())
        // {
        //     char ch = s[i++];
        //     if(isdigit(ch))
        //         num = 10 * num + (ch - '0');
        //     else if(ch == '(')
        //         num = calculate(s);
        //     else if(ch == '+' || ch == '-')
        //     {
        //         ans = ans + num * sign;
        //         num = 0;
        //         sign = ch == '+' ? 1 : -1;
        //     }
        //     else if(ch == ')')
        //         return (ans = ans + num * sign);
        // }
        // ans = ans + num * sign;
        // return ans;
    }
};