class Solution {
    public int findMaxLength(int[] nums) 
    {
         int maxLen= 0;
        //  for(int i = 0; i < nums.length; i++)
        //  {
        //     int zero = 0;
        //     int one = 0;

        //     for(int j = i; j < nums.length; j++)
        //     {
        //         if(nums[j] == 0)
        //             zero++;
        //         else
        //             one++;

        //         if(zero == one)
        //             maxLen = Math.max(maxLen, j - i + 1);
        //     }
        //  }

        int[] arr = new int[2 * nums.length + 1];
        Arrays.fill(arr, Integer.MIN_VALUE);

        arr[nums.length] = -1;

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += (nums[i] == 0 ? -1 : 1);

            if (arr[sum + nums.length] >= -1) {
                maxLen = Math.max(maxLen, i - arr[sum + nums.length]);
            } else {
                arr[sum + nums.length] = i;
            }
        }

        return maxLen;   
    }
}