class Solution {
    public List<List<Integer>> permute(int[] nums) 
    {
        List<List<Integer>> lst = new ArrayList<>();
        perms(0, lst, nums);

        return lst;
    }

    public static void perms(int i, List<List<Integer>> lst, int arr[])
    {
        if(i == arr.length)
        {
            List<Integer> temp = new ArrayList<>();
            for(int k = 0; k < arr.length; k++)
                temp.add(arr[k]);
            lst.add(temp);
            return;
        }

        for(int j = i; j < arr.length; j++)
        {
            arr[i] = arr[i] + arr[j] - (arr[j] = arr[i]);
            perms(i + 1, lst, arr);
            arr[i] = arr[i] + arr[j] - (arr[j] = arr[i]);
        }
    }
}