class Solution 
{
    public boolean containsDuplicate(int[] nums) 
    {
        // Arrays.sort(nums);
        // for(int i = 1; i < nums.length; i++)
        // {
        //     if(nums[i] == nums[i - 1])
        //         return true;
        // }    
        // return false;

        Set <Integer> se = new HashSet <Integer> ();
        for(int a : nums)
        {
            if(se.contains(a))
                return true;
            se.add(a);
        }

        return false;
    }
}