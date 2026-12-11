class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        int n = candidates.length;
        List<List<Integer>> res = new ArrayList<>();
        func(0, new ArrayList<>(), res, candidates, n, target);
        return res;
    }

    void func(int start, List<Integer> curr, List<List<Integer>> res, int[] nums, int n, int target) {
        if (target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        for (int i = start; i < n; i++) {
             if (nums[i] > target)
                continue;

            if (i > start && nums[i] == nums[i - 1])
                continue;

            curr.add(nums[i]);
            func(i + 1, curr, res, nums, n, target - nums[i]);
            curr.remove(curr.size() - 1);
        }

    }
}