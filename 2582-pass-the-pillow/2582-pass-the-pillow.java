class Solution {
    public int passThePillow(int n, int time) 
    {
        Queue <Integer> queue = new LinkedList<Integer>(); // doubly linkedlist 
        for(int i = 1; i <= n; i++)
        {
            queue.add(i);
        }
        int current = queue.remove();
        boolean forward = true;
        while(time > 0)
        {
            current = queue.remove();
            time--;
            if(queue.isEmpty())
            {
                Queue <Integer> nQueue = new LinkedList<Integer>();
                if(forward)
                {
                    for(int i = n - 1; i >= 1; i--)
                    {
                        nQueue.add(i);
                    }
                }
                else
                {
                    for(int i = 2; i <= n; i++)
                        nQueue.add(i);
                }
                queue = nQueue;
                forward = !forward;
            }
        }

        return current;
    }
}