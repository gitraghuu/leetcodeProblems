class Solution 
{
    public boolean isIsomorphic(String s, String t) 
    {
        int idxS[] = new int[200];
        int idxT[] = new int[200];

        int n = s.length();
        int m = t.length();
        if(n != m)
            return false;

        for(int i = 0; i < n; i++)
        {
            if(idxS[s.charAt(i)] != idxT[t.charAt(i)])
                return false;

            idxS[s.charAt(i)] = i + 1;
            idxT[t.charAt(i)] = i + 1;
        }

        return true;
    }
}