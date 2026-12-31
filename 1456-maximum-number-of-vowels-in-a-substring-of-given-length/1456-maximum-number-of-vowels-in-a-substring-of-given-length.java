class Solution {
    public boolean isVowel(char ch)
    {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
    public int maxVowels(String s, int k) 
    {
        int maxV = 0;
        int left = 0;
        int vowel = 0;
        for(int right = 0; right < s.length(); right++)
        {
            if(isVowel(s.charAt(right)))
                vowel++;
            if((right - left + 1) == k)
            {
                maxV = Math.max(maxV, vowel);
                if(isVowel(s.charAt(left)))
                    vowel--;
                left++;
            }
        }
        return maxV;
    }
}