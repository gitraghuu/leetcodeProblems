class Solution 
{
public:
    int evalRPN(vector<string>& tokens) 
    {
        stack<int> stack;

        for (string s : tokens) {
            if (s == "+" || s == "-" || s == "*" || s == "/" || s == "^") {
                int b = stack.top(); stack.pop();
                int a = stack.top(); stack.pop();

                if (s == "+") stack.push(a + b);
                else if (s == "-") stack.push(a - b);
                else if (s == "*") stack.push(a * b);
                else if (s == "/") stack.push(a / b);
                else if (s == "^") stack.push(pow(a, b));
            } else {
                stack.push(stoi(s)); // handles negatives and multi-digit numbers
            }
        }

        return stack.top();
    }
};