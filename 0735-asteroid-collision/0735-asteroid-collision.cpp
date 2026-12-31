class Solution 
{
public:
    vector<int> asteroidCollision(vector<int>& asteroids) 
    {
        stack <int> st;
        for(auto num : asteroids)
        {
            if(st.empty() || (num > 0))
                st.push(num);
            else
            {
                while(!st.empty() && (st.top() > 0) && (st.top() < abs(num)))
                    st.pop();
                if(st.empty() || (st.top() < 0))
                    st.push(num);
                if(st.top() == abs(num))
                    st.pop();
            }
        }
        vector <int> ans;
        while(!st.empty())
        {
            ans.push_back(st.top());
            st.pop();
        }
        reverse(ans.begin(), ans.end());
        return ans;
    }
};