class Solution 
{
    public List<List<String>> groupAnagrams(String[] strs) 
    {
        Map <String, List<String>> mp = new HashMap<>();
        List<List<String>> lst = new ArrayList<>();
        for(int i = 0; i < strs.length; i++)
        {
            char a[] = strs[i].toCharArray();
            Arrays.sort(a);
            String ky = String.valueOf(a);

            if(!mp.containsKey(ky))
                mp.put(ky, new ArrayList<>());
            
            mp.get(ky).add(strs[i]);
        }
        return new ArrayList<>(mp.values());
    }
}