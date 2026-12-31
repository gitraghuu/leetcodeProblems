class Solution 
{
    public int[] maxSlidingWindow(int[] nums, int k) 
    {
        int n = nums.length;
        int arr[] = new int[n - k + 1];
        int ri = 0;
        Deque <Integer> que = new ArrayDeque <Integer> ();
        for(int i = 0; i < n; i++)
        {
            if(!que.isEmpty() && que.peek() == i - k)
                que.poll();
            
            while(!que.isEmpty() && nums[que.peekLast()] < nums[i])
                que.pollLast();
        que.offer(i);
        if(i >= k - 1)
            arr[ri++] = nums[que.peek()];
        }
        return arr;
    }
}