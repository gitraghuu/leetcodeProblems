class Solution 
{
    int i = 0;
    public int calculate(String s) 
    {
        int num = 0, sign = 1, ans = 0;
        
        while(i < s.length())
        {
            char ch = s.charAt(i++);
            if(Character.isDigit(ch))
                num = 10 * num + (ch - '0');
            else if(ch == '(')
                num = calculate(s);
            else if(ch == '+' || ch == '-')
            {
                ans = ans + num * sign;
                num = 0;
                sign = ch == '+' ? 1 : -1;
            }
            else if(ch == ')')
                return (ans = ans + num * sign);
        }
        ans = ans + num * sign;
        return ans;
        // int len = s.length(), sign = 1, ans = 0, currNo = 0;
        // Stack <Integer> stack = new Stack <Integer>();
        // for(int i = 0; i < len; i++)
        // {
        //     if(Character.isDigit(s.charAt(i)))
        //     {
        //         currNo = s.charAt(i) - '0';
        //         while(i + 1 < len && Character.isDigit(s.charAt(i + 1)))
        //         {
        //             currNo = currNo * 10 + (s.charAt(i + 1) - '0');
        //             i++;
        //         }
        //         currNo = currNo * sign;
        //         ans += currNo * sign;/
        //         currNo = 0;
        //         sign = 1;
        //     }
        //     else if(s.charAt(i) == ' ')
        //         continue;
        //     else if(s.charAt(i) == '+')
        //         sign = 1;
        //     else if(s.charAt(i) == '-')
        //         sign = -1;
        //     else if(s.charAt(i) == '(')
        //     {
        //         stack.push(ans);
        //         stack.push(sign);
        //         ans = 0;
        //         sign = 1;
        //     }
        //     else if(s.charAt(i) == ')')
        //     {
        //         int a = stack.pop();
        //         ans *= a;
        //         int b = stack.pop();
        //         ans += b;
        //     }
        // }
        // return ans;    
    }
}