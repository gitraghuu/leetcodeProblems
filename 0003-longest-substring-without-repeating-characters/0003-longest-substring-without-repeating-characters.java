class Solution 
{
    public int lengthOfLongestSubstring(String s) 
    {
        if(s.length() == 0)
            return 0;
        StringBuilder sb = new StringBuilder();
        int maxCount = Integer.MIN_VALUE;
        for(char ch : s.toCharArray())
        {
            String a = String.valueOf(ch);
            int idx = sb.indexOf(a);
            if(idx != -1)
                sb.delete(0, idx + 1);

            sb.append(a);
            maxCount = Math.max(maxCount, sb.length());
        }

        return maxCount;
    }
}