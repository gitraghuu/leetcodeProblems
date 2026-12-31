class Solution 
{
    static int i = 0;
    public String decodeString(String s) 
    {
        i = 0;
        return decode(s);
    }
    public static String decode(String s)
    {
        StringBuilder res = new StringBuilder();
        int a = 0;
        while(i < s.length())
        {
            char c = s.charAt(i);
            if(Character.isDigit(c))
            {
                a = a * 10 + (c - '0');
                i++;
            }
            else if(c == '[')
            {
                i++;
                String temp = decode(s);
                for(int k = 0; k < a; k++)
                    res.append(temp);
                a = 0;
            }
            else if(c == ']')
            {
                i++;
                return res.toString();
            }
            else 
            {
                res.append(c);
                i++;
            }
        }
        return res.toString();
    }
}