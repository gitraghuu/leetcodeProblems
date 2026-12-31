class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) 
    {
        Queue <int[]> queue = new LinkedList<int[]>();
        for(int i = 0; i < tickets.length; i++)
        {
            queue.add(new int[]{i, tickets[i]}); //[0, 0], [1, 1], [2, 0]
        }
        int time = 0;
        while(!queue.isEmpty())
        {
            int person[] = queue.remove();
            person[1]--;

            time++;

            if(person[1] == 0)
            {
                if(person[0] == k)
                    return time;
            }
            else
            queue.add(person);
        }
        return time;
    }
}