class Solution 
{
public:
    vector<vector<int>> generate(int numRows) 
    {
        vector<vector<int>> res;
        for(int i = 0; i < numRows; i++)
        {
            int a = 1;
            vector<int> temp;
            for(int j = 0; j <= i; j++)
            {
                if(j == 0)
                    temp.push_back(a);
                else 
                {
                    a = a * (i - j + 1) / j;
                    temp.push_back(a);
                }
            }
            res.push_back(temp);
        }
        return res;
        // vector<vector<int>> res;
        // res.push_back({1});
        // for(int i = 0; i < numRows - 1; i++)
        // {
        //     vector<int> temp = res.back();
        //     temp.insert(temp.begin(), 0);
        //     temp.push_back(0);

        //     vector<int> row;
        //     for(int j = 0; j < temp.size() - 1; j++)
        //         row.push_back(temp[j] + temp[j + 1]);
            
        //     res.push_back(row);
        // }
        // return res;
    }
};