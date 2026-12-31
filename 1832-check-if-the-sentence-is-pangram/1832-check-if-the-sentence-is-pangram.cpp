class Solution {
public:
    bool checkIfPangram(string sentence) 
    {
        vector <bool> v(26, false);
        for(int i = 0; i < sentence.length(); i++)
        {
            if(sentence[i] >= 'a' && sentence[i] <= 'z')
                v[sentence[i] - 'a'] = true; // sentence[i] = 'e'
                //    'c' - 'a' ->   101 - 97
        }
        for(char ch : v)
        {
            if(ch == false)
                return false;
        }
        return true;
    }
};   //    a       b     c      d       e
// 26 -> [true, true, true, true, true]