class Solution {
public:
    int alternateDigitSum(int n) 
    {
        string str = to_string(n);
        int sum = 0;
        for(int i = 0; i < str.length(); i++)
        {
            int x = str[i] - '0';
            if(i % 2 == 0)
                sum += x;
            else
                sum -= x;
        }    
        return sum;
    }
};

// 886996 
// sum = 0 
// +  -  +  -  +  -  
// 8  8  6  9  9  6 
// 8  0  6  -3 6  0