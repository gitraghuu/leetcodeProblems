class Solution {
    public int firstUniqChar(String s) 
    {
        int freq[] = new int[26];
        Queue <Integer> queue = new LinkedList<Integer>();
        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);
            freq[ch - 'a']++; // ch = d -> 100 - 97 = 3

            queue.add(i);

            while(!queue.isEmpty() && freq[s.charAt(queue.peek()) - 'a'] > 1)
                queue.remove();
        }

        if(queue.isEmpty())
            return -1;
        
        return queue.peek();
    }
}