class Solution 
{
    public int leastInterval(char[] tasks, int n) 
    {
        int arr[] = new int[26];
        int max = 0;
        int maxCount = 0;
        for(char c : tasks)
        {
            arr[c - 'A']++;
            if(max == arr[c - 'A'])
                maxCount++;
            else if(max < arr[c - 'A'])
            {
                max = arr[c - 'A'];
                maxCount = 1;
            }
        }
        int partCount = max - 1;
        int partLength = n - (maxCount - 1);
        int emptySlots = partCount * partLength;
        int availableTasks = tasks.length - max * maxCount;
        int idles = Math.max(0, emptySlots - availableTasks);

        return tasks.length + idles;

    }
}