class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) 
    {
        HashSet <Integer> hs = new HashSet <Integer>();
        for(int i = 0; i < nums.length; i++)
        {
            if(hs.contains(nums[i]))
                return true;
            
            hs.add(nums[i]);
            if(hs.size() > k)
                hs.remove(nums[i - k]);
        }     
        return false;
    }
}
// 0 1 2 3
// 1 2 3 1
//  1 2 3 