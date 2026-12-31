class Solution {
    public boolean isPerfectSquare(int num) 
    {
        // int a = (int)Math.sqrt(num);
        long a = 1;
        while(a * a < num)
            a++;
        return a * a == num;    
    }
}