class Solution {
public:
    int fib(int n) 
    {
        // // base case
        // if(n <= 1)
        //     return n;

        // // recursive case
        // return fib(n - 1) + fib(n - 2);   

        if(n <= 1)
            return n;
        int dp[n + 1];
        dp[0] = 0;
        dp[1] = 1;

        for(int i = 2; i<= n; i++)
        {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];

    }
};