class Solution 
{
public:
    bool isVowel(char ch)
    {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
    int maxVowels(string s, int k) 
    {
        int maxV = 0;
        int left = 0;
        int vowel = 0;
        for(int right = 0; right < s.size(); right++)
        {
            if(isVowel(s[right]))
                vowel++;
            if((right - left + 1) == k)
            {
                maxV = max(maxV, vowel);
                if(isVowel(s[left]))
                    vowel--;
                left++;
            }
        }
        return maxV;
    }
};