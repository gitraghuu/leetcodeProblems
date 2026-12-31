class Solution 
{
    public int maxPoints(int[][] points) 
    {
        if(points.length <= 2)
            return points.length;
        
        int res = 2;
        for(int i = 0; i < points.length; i++)
        {
            for(int j = i + 1; j < points.length; j++)
            {
                int total = 2;
                for(int k = j + 1; k < points.length; k++)
                {
                    int x1 = points[i][0], x2 = points[j][0];
                    int y1 = points[i][1], y2 = points[j][1];
                    int x3 = points[k][0], y3 = points[k][1];
                    // if(k !=i && k!= j)
                    // {
                        if((y2 - y1) * (x3 - x1) == (y3 - y1) * (x2 - x1))
                            total++;
                    // }
                }
                res = Math.max(total, res);
            }
        }
        return res;
    }
}