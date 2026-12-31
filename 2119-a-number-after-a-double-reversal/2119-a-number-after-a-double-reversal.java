class Solution {
    public boolean isSameAfterReversals(int num) 
    {
        int rev1 = revNum(num);
        int rev2 = revNum(rev1);

        return rev2 == num;   
    }
    public int revNum(int a)
    {
        int rev = 0;
        while(a > 0)
        {
            int rem = a % 10;
            rev = rev * 10 + rem;
            a /= 10;
        }
        return rev;
    }
}