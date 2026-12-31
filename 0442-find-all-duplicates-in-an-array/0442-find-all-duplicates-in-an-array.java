class Solution 
{
    public List<Integer> findDuplicates(int[] nums) 
    {
        List<Integer> result = new ArrayList<Integer>();

        // for(int i = 0; i < nums.length; i++)
        // {
        //     int count = 0;
        //     for(int j = i + 1; j < nums.length; j++)
        //     {
        //         if(nums[i] == nums[j])
        //             count += 2;
        //     }
        //     if(count == 2)
        //         result.add(nums[i]);
        // }

        HashMap<Integer, Integer> hm = new HashMap<Integer, Integer>();

        for(int i = 0; i < nums.length; i++)
        {
            hm.put(nums[i], hm.getOrDefault(nums[i], 0) + 1);

            if(hm.getOrDefault(nums[i], 0) == 2)
                result.add(nums[i]);
        }

        return result;
    }
}