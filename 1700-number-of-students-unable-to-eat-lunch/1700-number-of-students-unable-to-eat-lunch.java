class Solution {
    public int countStudents(int[] students, int[] sandwiches) 
    {
        Queue <Integer> queue = new LinkedList<Integer>();
        for(int st : students)
            queue.add(st);
        
        int top = 0;
        int rotations = 0;

        while(!queue.isEmpty())
        {
            if(queue.peek() == sandwiches[top])
            {
                queue.remove();
                top++;
                rotations = 0;
            }
            else
            {
                queue.add(queue.remove());
                rotations++;

                if(rotations == queue.size())
                    break;
            }
        }

        return rotations;
    }
}