class Solution {
    public int finalValueAfterOperations(String[] operations) 
    {
        int x = 0;
        for(String a : operations)
        {
            // if(a.equals("++X") || a.equals("X++"))
            if(a.charAt(1) == '+')
                x++;
            else
                x--;
        }    
        return x;
    }
}