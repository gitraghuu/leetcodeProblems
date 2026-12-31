class Solution {
    public boolean isAnagram(String s, String t) 
    {
        char sS[] = s.toCharArray();
        char tT[] = t.toCharArray();

        Arrays.sort(sS);
        Arrays.sort(tT);
        s = new String(sS);
        t = new String(tT);
        return s.equals(t);    
    }
}