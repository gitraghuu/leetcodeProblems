class Solution 
{
    public int[] asteroidCollision(int[] asteroids) 
    {
        Stack <Integer> stack = new Stack<Integer>();
        for(int num : asteroids)
        {
            if(stack.isEmpty() || (num > 0))
                stack.push(num);
            else 
            {
                while(!stack.isEmpty() && (stack.peek() > 0) && (stack.peek() < Math.abs(num)))
                    stack.pop();
                if(stack.isEmpty() || (stack.peek() < 0))
                    stack.push(num);
                if(stack.peek() == Math.abs(num))
                    stack.pop();
            }
        }
        int ans[] = new int[stack.size()];
        for(int i = stack.size() - 1; i >= 0; i--)
        {
            ans[i] = stack.pop();
        }
        return ans;
    }
}