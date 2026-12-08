class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long ts = 0;
        for (int x : nums) {
            ts += x;
        }
        long lsum = 0;
        long rsum = 0;
        long ans = Long.MAX_VALUE;
        int ind = -1;

        for (int i = 0; i < n; i++) {
            lsum += nums[i];
            rsum = ts - lsum;
            long lsuma = (lsum) / (i + 1);
           long rsuma = (i == n - 1) ? 0 : rsum / (n - i - 1);
            long abs = Math.abs(lsuma - rsuma);
            if (ans > abs) {
                ans = abs;
                ind = i;
            }
        }
        return ind;
    }
}