class Solution 
{
    public List<List<Integer>> combinationSum(int[] candidates, int target) 
    {
        List<List<Integer>> list = new ArrayList<>();
        List <Integer> list1 = new ArrayList<>();
        findCombinations(0, candidates, target, list, list1);

        return list; 
    }
    public void findCombinations(int idx, int arr[], int target, List<List<Integer>> list, List <Integer> list1)
    {
        if(idx == arr.length)
        {
            if(target == 0)
                list.add(new ArrayList<>(list1));
            return;
        }

        if(arr[idx] <= target)
        {
            list1.add(arr[idx]);
            findCombinations(idx, arr, target - arr[idx], list, list1);
            list1.remove(list1.size() - 1);
        }
        findCombinations(idx + 1, arr, target, list, list1);
    }
}