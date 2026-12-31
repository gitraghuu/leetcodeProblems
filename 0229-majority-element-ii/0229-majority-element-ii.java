class Solution 
{
    public List<Integer> majorityElement(int[] nums) 
    {
        int n = nums.length;
        int count1 = 0, count2 = 0, a = Integer.MIN_VALUE, b = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++) 
        {
            if(count1 == 0 && b != nums[i])
            {
                count1 = 1;
                a = nums[i];
            }
            else if(count2 == 0 && a != nums[i])
            {
                count2 = 1;
                b = nums[i];
            }
            else if(nums[i] == a)
                count1++;
            else if(nums[i] == b)
                count2++;
            
            else 
            {
                count1--;
                count2--;
            }
        }
        List <Integer> list = new ArrayList<Integer>();
        count1 = 0;
        count2 = 0;
        for(int i = 0; i < n; i++)
        {
            if(nums[i] == a)
                count1++;
            if(nums[i] == b)
                count2++;
        }
        int min = (int) (n / 3) + 1;
        if(count1 >= min)
            list.add(a);
        if(count2 >= min)
            list.add(b);

        return list;
    }
}