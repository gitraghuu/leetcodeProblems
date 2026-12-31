class Solution {
    public String simplifyPath(String path) 
    {
        Stack <String> st = new Stack <String>();
        String dir[] = path.split("/");
        for(String s : dir)
        {
            if(s.equals(".") || s.isEmpty())
                continue;
            else if(s.equals(".."))
            {
                if(!st.isEmpty())
                    st.pop();
            }
            else
            {
                st.push(s);
            }
        }
        return "/" + String.join("/", st);
    }
}