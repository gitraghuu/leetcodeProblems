class Solution {
public:
    int mostWordsFound(vector<string>& sentences) 
    {
        int max = 0;
        int len = sentences.size();
        for(int i = 0; i < len; i++)
        {
            int count = 1;
            string s = sentences[i];
            int sLen = s.length();
            for(int j = 0; j < sLen; j++)
            {
                if(s[j] == ' ')
                    count++;
            }
            max = count > max ? count : max;
        }    
        return max;
    }
};