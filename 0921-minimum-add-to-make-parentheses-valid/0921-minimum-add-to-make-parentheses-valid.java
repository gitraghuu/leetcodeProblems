class Solution 
{
    public int minAddToMakeValid(String s) 
    {
        int left = 0, right = 0, result = 0;
        for(char ch : s.toCharArray())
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
        // Stack <Character> stack = new Stack<Character>();
        // for(char ch : s.toCharArray())
        // {
        //     if(ch == '(')
        //         stack.push(ch);
        //     else if(ch == ')')
        //     {
        //         if(!stack.isEmpty() && stack.peek() == '(')
        //             stack.pop();
        //         else 
        //             stack.push(ch);
        //     }
        // }
        // return stack.size();
    }
}