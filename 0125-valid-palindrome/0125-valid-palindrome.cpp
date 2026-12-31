class Solution 
{
public:
    bool isPalindrome(string s) 
    {
        int l = 0;
        int r = s.length() - 1;
        while(l < r)
        {
            // char ch = tolower(s[i]);
            if(!isalnum(s[l]))  // $
                l++;
            else if(!isalnum(s[r]))
                r--;

            else if(tolower(s[l]) != tolower(s[r]))
                return false;
            else
            {
                l++;
                r--;
            }
        }
        return true;






















        // int left = 0, right = s.length() - 1;
        // // for(int i = 0; i < s.length(); i++)
        // // {
        // //     s[i] = tolower(s[i]);
        // // }
        // while(left <= right)
        // {
        //     if(!isalnum(s[left]))
        //         left++;
        //     else if(!isalnum(s[right]))
        //         right--;
        //     else if(tolower(s[left]) == tolower(s[right]))
        //     {    
        //         left++;
        //         right--;
        //     }
        //     else 
        //         return false;
        // }
        // return true;
    }
};