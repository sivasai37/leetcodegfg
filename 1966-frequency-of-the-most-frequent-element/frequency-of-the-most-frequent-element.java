class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        long sum = 0;
        int maxLen = 0;
        int j = 0;

        for(int i = 0; i < n; i++) {
            sum += nums[i];

            while((long)nums[i] * (i - j + 1) - sum > k) {
                sum -= nums[j];
                j++;
            }

            maxLen = Math.max(i - j + 1, maxLen);
        }

        return maxLen;
    }
}