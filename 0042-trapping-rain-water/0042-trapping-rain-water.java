class Solution 
{
    public int trap(int[] arr) 
    {
        // int result = 0;
        // int left[] = new int[arr.length];
        // int right[] = new int[arr.length];
        // left[0] = arr[0];
        // for(int i = 1; i < arr.length; i++)
        //     left[i] = Math.max(left[i - 1], arr[i]);
        // right[arr.length - 1] = arr[arr.length - 1];
        // for(int i = arr.length - 2; i >= 0; i--)
        //     right[i] = Math.max(right[i + 1], arr[i]);
        // for(int i = 0; i < arr.length; i++)
        //     result += Math.min(left[i], right[i]) - arr[i];
        
        // return result;
        int result = 0;
        int left = 0, right = arr.length - 1, leftMax = 0, rightMax = 0;
        while(left <= right)
        {
            if(arr[left] <= arr[right])
            {
                if(arr[left] > leftMax)
                    leftMax = arr[left];
                else 
                    result += leftMax - arr[left];
                left++;
            }
            else 
            {
                if(arr[right] >= rightMax)
                    rightMax = arr[right];
                else 
                    result += rightMax - arr[right];
                right --;
            }
        }
        return result;


    }
}