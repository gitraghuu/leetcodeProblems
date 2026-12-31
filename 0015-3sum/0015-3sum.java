class Solution 
{
    public List<List<Integer>> threeSum(int[] nums) 
    {
        // Arrays.sort(nums);
        // Set <List<Integer>> set = new HashSet<>();
        // List <List<Integer>> list = new LinkedList<>();
        // for(int i = 0; i < nums.length - 2; i++)
        // {
        //     for(int j = i + 1; j < nums.length - 1; j++)
        //     {
        //         for(int k = j + 1; k < nums.length; k++)
        //         {
        //             if(nums[i]+nums[j]+nums[k] == 0)
        //             {
        //                 set.add(Arrays.asList(nums[i], nums[j], nums[k]));
        //             }
        //         }
        //     }
        // }  
        Arrays.sort(nums);
        List <List<Integer>> list = new ArrayList<>();
        for(int i = 0; i < nums.length - 2; i++)
        {
            if(i > 0 && nums[i] == nums[i - 1])
                continue;
            int left = i + 1;
            int right = nums.length - 1;
            while(left < right)
            {
                if((nums[i] + nums [left] + nums[right]) == 0)
                {
                    list.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while(left < right && nums[left] == nums[left + 1])
                        left++;
                    while(left < right && nums[right] == nums[right - 1])
                        right --;
                    
                    left++;
                    right--;
                }
                else if((nums[i] + nums [left] + nums[right]) < 0)
                    left++;
                else 
                    right--;
            }
        }
        // list.addAll(set);  
        return list;
    }
}