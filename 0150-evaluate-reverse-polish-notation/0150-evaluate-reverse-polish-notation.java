class Solution {
    public int evalRPN(String[] tokens) 
    {
        Stack <Integer> st = new Stack<Integer>();
        for(String s : tokens)
        {
            switch(s)
            {
                case "+":
                {
                    // int a = st.pop();
                    // int b = st.pop();
                    // st.push(a + b);
                    st.push(st.pop() + st.pop());
                    break;
                }
                case "-":
                {
                    // int b = st.pop();
                    // int a = st.pop();
                    // st.push(a - b);
                    st.push(-(st.pop() - st.pop()));
                    break;
                }
                case "*":
                {
                    // int a = st.pop();
                    // int b = st.pop();
                    // st.push(a * b);
                    st.push(st.pop() * st.pop());
                    break;
                }
                case "/":
                {
                    int a = st.pop();
                    st.push(st.pop() / a);
                    break;
                }
                default:
                {
                    st.push(Integer.parseInt(s));
                }
            }
        }
        return st.pop();
    }
}