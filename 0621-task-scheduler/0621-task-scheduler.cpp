class Solution 
{
public:
    int leastInterval(vector<char>& tasks, int n) 
    {
        vector <int> arr(26, 0);
        int maxL = 0;
        int maxCount = 0;
        for(char c : tasks)
        {
            arr[c - 'A']++;
            if(maxL == arr[c - 'A'])
                maxCount++;
            else if(maxL < arr[c - 'A'])
            {
                maxL = arr[c - 'A'];
                maxCount = 1;
            }
        }
        int partCount = maxL - 1;
        int partLength = n - (maxCount - 1);
        int emptySlots = partCount * partLength;
        int availableTasks = tasks.size() - maxL * maxCount;
        int temp = 0;
        int idles = max(temp, (emptySlots - availableTasks));

        return tasks.size() + idles;
    }
};