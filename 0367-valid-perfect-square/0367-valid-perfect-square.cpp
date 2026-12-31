class Solution {
public:
    bool isPerfectSquare(int num) 
    {
        // int a = sqrt(num);
        // return a * a == num; 
        long a = 1;
        while(a * a < num)
            a++;
        return a * a == num;   
    }
};