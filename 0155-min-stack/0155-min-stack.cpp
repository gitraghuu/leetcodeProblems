class MinStack {
    private:
        std::stack<std::pair<int, int>> stack;
public:
    // stack <int> Stack;
    // stack <int> minStack;
    MinStack() 
    {
        
    }
    
    void push(int val) 
    {
        if(stack.empty())
        {
            stack.push({val, val});
            return;
        }
        int min = stack.top().second;
        stack.push({val, std::min(val, min)});
        // Stack.push(val);
        // if(minStack.empty() || val <= minStack.top())
        //     minStack.push(val);    
    }
    
    void pop() 
    {
        stack.pop();
        // int popped = Stack.top();
        // Stack.pop();
        // if(popped == minStack.top())
        //     minStack.pop();    
    }
    
    int top() 
    {
        return stack.top().first;
        // return Stack.top();    
    }
    
    int getMin() 
    {
        return stack.top().second;
        // return minStack.top();    
    }
};

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack* obj = new MinStack();
 * obj->push(val);
 * obj->pop();
 * int param_3 = obj->top();
 * int param_4 = obj->getMin();
 */