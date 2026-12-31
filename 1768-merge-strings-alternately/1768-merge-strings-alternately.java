class Solution {
    public String mergeAlternately(String word1, String word2) 
    {
         String res = "";
         int a = word1.length();
         int b = word2.length();
         for(int i = 0; i < (int)Math.max(a, b); i++)
         {
            if(i < word1.length())
                res = res + word1.charAt(i);
            if(i < word2.length())
                res = res + word2.charAt(i);
         }   
         return res;
    }
}