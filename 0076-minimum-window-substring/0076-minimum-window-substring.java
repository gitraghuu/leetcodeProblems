class Solution {
    public String minWindow(String s, String t) 
    {
        if(s.isEmpty() || t.isEmpty() || s.length() < t.length())
            return "";
        
        int arr[] = new int[128];

        int count = t.length();
        int start = 0;
        int end = 0;
        int minLen = Integer.MAX_VALUE;
        int startIdx = 0;

        for(char c : t.toCharArray())
            arr[c]++;
        
        while(end < s.length())
        {
            if(arr[s.charAt(end++)] -- > 0)
                count--;
            while(count == 0)
            {
                if(end - start < minLen)
                {
                    startIdx = start;
                    minLen = end - start;
                }
                if(arr[s.charAt(start++)]++ == 0)
                    count++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(startIdx, startIdx + minLen);
    }
}