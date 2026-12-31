class Solution 
{
public:
    int maxPoints(vector<vector<int>>& points) 
    {
        if(points.size() <= 2)
            return points.size();
        
        int res = 2;
        for(int i = 0; i < points.size(); i++)
        {
            for(int j = i + 1; j < points.size(); j++)
            {
                int total = 2;
                for(int k = j + 1; k < points.size(); k++)
                {
                    int x1 = points[i][0], x2 = points[j][0];
                    int y1 = points[i][1], y2 = points[j][1];
                    int x3 = points[k][0], y3 = points[k][1];

                    if((y2 - y1) * (x3 - x1) == (y3 - y1) * (x2 - x1))
                        total++;
                }
                res = max(total, res);
            }
        }
        return res;
    }
};