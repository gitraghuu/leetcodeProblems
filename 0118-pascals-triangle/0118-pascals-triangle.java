class Solution 
{
    public List<List<Integer>> generate(int numRows) 
    {
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < numRows; i++)
        {
            int a = 1;
            List<Integer> temp = new ArrayList<>();
            for(int j = 0; j <= i; j++)
            {
                if(j == 0)
                    temp.add(a);
                else 
                {
                    a = a * (i - j + 1) / j;
                    temp.add(a);
                }
            }
            res.add(temp);
        }
        return res;
        // List<List<Integer>> res = new ArrayList<>();
        // res.add(List.of(1));

        // for(int i = 0; i < numRows - 1; i++)
        // {
        //     List<Integer> temp = new ArrayList<>();
        //     temp.add(0);
        //     temp.addAll(res.get(res.size() - 1));
        //     temp.add(0);
        //     List <Integer> temp1 = new ArrayList<>();

        //     for(int j = 0; j < temp.size() - 1; j++)
        //         temp1.add(temp.get(j) + temp.get(j + 1));

        //     res.add(temp1);
        // }
        // return res;
    }
}