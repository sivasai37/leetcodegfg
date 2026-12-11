class Solution {

    public List<List<Integer>> findSubsequences(int[] nums) {

        List<List<Integer>> res = new ArrayList<>();

        func(0, nums, new ArrayList<>(), res);

        return res;
    }

    void func(int ind, int[] nums,
              List<Integer> path,
              List<List<Integer>> res) {

       
        if (path.size() >= 2) {
            res.add(new ArrayList<>(path));
        }

      
        Set<Integer> used = new HashSet<>();

        for (int i = ind; i < nums.length; i++) {

            if (!path.isEmpty() && nums[i] < path.get(path.size() - 1)) {
                continue;
            }
            if (used.contains(nums[i])) {
                continue;
            }
            used.add(nums[i]);
            path.add(nums[i]);
            func(i + 1, nums, path, res);
            path.remove(path.size() - 1);
        }
    }
}