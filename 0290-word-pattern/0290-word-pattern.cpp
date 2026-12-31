class Solution 
{
public:
    bool wordPattern(string pattern, string s) 
    {
        unordered_map <char, string> mp;
        vector <string> words;
        istringstream iss(s);
        string word;

        while(iss >> word)
            words.push_back(word);

        if(pattern.size() != words.size())
            return false;
        
        for(int i = 0; i < pattern.size(); i++)
        {
            char ch = pattern[i];
            if(mp.count(ch))
            {
                if(mp[ch] != words[i])
                    return false;
            }
            else 
            {
                for(const auto& entry : mp)
                {
                    if(entry.second == words[i])
                        return false;
                }
                mp[ch] = words[i];
            }
        }
        return true;
    }
};