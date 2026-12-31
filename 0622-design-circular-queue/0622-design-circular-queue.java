class MyCircularQueue {
    int queue[];
    int front = 0;
    int back = 0;
    int size;
    public MyCircularQueue(int k) 
    {
        queue = new int[k + 1];
        size = k + 1;
    }
    
    public boolean enQueue(int value) 
    {
        if(isFull())
            return false;
        queue[back] = value;
        back = (back + 1) % size;
        return true;
    }
    
    public boolean deQueue() 
    {
        if(isEmpty())
            return false;

        front = (front + 1) % size;
        return true; 
    }
    
    public int Front() 
    {
        if(isEmpty())
            return -1;
        return queue[front];
    }
    
    public int Rear() 
    {
        if(isEmpty())
            return -1;
        
        return queue[(back - 1 + size) % size];
    }
    
    public boolean isEmpty() 
    {
        // front == -1
        return front == back;    
    }
    
    public boolean isFull() 
    {
        // rear == size;
        return (back + 1) % size == front;   
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */