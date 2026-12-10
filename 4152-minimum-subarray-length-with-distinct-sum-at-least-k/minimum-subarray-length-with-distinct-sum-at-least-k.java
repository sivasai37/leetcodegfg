class Solution {
    public int minLength(int[] nums, int k) {
        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int j = 0;

        HashMap<Integer, Integer> hm = new HashMap<>();
        int sum = 0;
        for (int i = 0; i < n; i++) {
            hm.put(nums[i], hm.getOrDefault(nums[i], 0) + 1);
            if (hm.get(nums[i]) == 1) {
                sum += nums[i];
            }
            while (sum >= k) {
                hm.put(nums[j], hm.getOrDefault(nums[j], 0) - 1);
                if (hm.get(nums[j]) == 0) {
                    sum -= nums[j];
                }
                min = Math.min(i - j + 1, min);
                j++;
            }
        }
        return min==Integer.MAX_VALUE?-1:min;
    }
}