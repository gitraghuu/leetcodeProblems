class Solution {
public:
    string defangIPaddr(string address) 
    {
        string s;
        for(int i = 0; i < address.length(); i++)
        {
            if(isalnum(address[i])) 
                s.push_back(address[i]);
            else
            {
                s.push_back('[');
                s.push_back('.');
                s.push_back(']');
            }
        }
        return s;
    }
};



// 1.1.1.1 -> 1[.]1[.]1[.]1
// string st;
//for i = 0 -> n
// if(isalnum(s[i])) -> st.push_back(s[i])
// else -> st.push_back("[") , ("."), ("]")