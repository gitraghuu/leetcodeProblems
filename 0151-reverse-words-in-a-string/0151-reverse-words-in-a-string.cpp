class Solution 
{
public:
    string reverseWords(string s) 
    {
        vector <string> str;
        string word;
        istringstream res(s);

        while(res >> word)
            str.push_back(word);
        
        reverse(str.begin(), str.end());

        ostringstream result;
        for(int i = 0; i < str.size(); i++)
        {
            result << str[i];
            if(i < str.size() - 1)
                result << " ";
        }
        return result.str();
    }
};