
class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Insert all elements into HashSet
        for (int x : nums) {
            set.add(x);
        }

        int best = 0;

        for (int x : set) {

            // Check if x is the starting element
            if (!set.contains(x - 1)) {

                int y = x + 1;

                // Find consecutive elements
                while (set.contains(y)) {
                    y++;
                }

                best = Math.max(best, y - x);
            }
        }

        return best;
    }
}
