class Solution {

    public List<List<Integer>> findSubsequences(int[] nums) {

        List<List<Integer>> res = new ArrayList<>();

        func(0, nums, new ArrayList<>(), res);

        return res;
    }

    void func(int ind, int[] nums,
              List<Integer> path,
              List<List<Integer>> res) {

        // A valid subsequence must have at least 2 elements
        if (path.size() >= 2) {
            res.add(new ArrayList<>(path));
        }

        // Avoid duplicates at the current recursion level
        Set<Integer> used = new HashSet<>();

        for (int i = ind; i < nums.length; i++) {

            // Maintain non-decreasing order
            if (!path.isEmpty() && nums[i] < path.get(path.size() - 1)) {
                continue;
            }

            // Skip duplicate values at the same recursion level
            if (used.contains(nums[i])) {
                continue;
            }

            used.add(nums[i]);

            // Pick the current element
            path.add(nums[i]);

            func(i + 1, nums, path, res);

            // Backtrack
            path.remove(path.size() - 1);
        }
    }
}