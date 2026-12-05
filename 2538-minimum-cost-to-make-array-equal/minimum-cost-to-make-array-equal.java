class Solution {

    public long minCost(int[] nums, int[] cost) {

        int low = Integer.MAX_VALUE;
        int high = 0;

        for (int x : nums) {
            low = Math.min(low, x);
            high = Math.max(high, x);
        }

        long ans = Long.MAX_VALUE;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            long currentCost = getCost(mid, nums, cost);
            long nextCost = getCost(mid + 1, nums, cost);

            // Keep the best answer seen so far
            ans = Math.min(ans, currentCost);

            if (currentCost < nextCost) {
                // Cost increases when going right
                // So move left
                high = mid - 1;
            } else {
                // Cost decreases when going right
                // So move right
                low = mid + 1;
            }
        }

        return ans;
    }

    private long getCost(int target, int[] nums, int[] cost) {

        long total = 0;
        for (int i = 0; i < nums.length; i++) {
            total += (long) Math.abs((long) nums[i] - target) * cost[i];
        }
        return total;
    }
}