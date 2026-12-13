
class Solution {
    public int minimumMountainRemovals(int[] nums) {

        int n = nums.length;

        int[] lis = new int[n];
        int[] lds = new int[n];

        // Initialize
        for (int i = 0; i < n; i++) {
            lis[i] = 1;
            lds[i] = 1;
        }

        // LIS: Increasing subsequence ending at i
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {

                if (nums[i] > nums[j]) {
                    lis[i] = Math.max(lis[i], lis[j] + 1);
                }
            }
        }

        // LDS: Decreasing subsequence starting at i
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {

                if (nums[i] > nums[j]) {
                    lds[i] = Math.max(lds[i], lds[j] + 1);
                }
            }
        }

        int maxMountain = 0;

        // Find maximum valid mountain
        for (int i = 0; i < n; i++) {

            if (lis[i] > 1 && lds[i] > 1) {

                maxMountain = Math.max(
                    maxMountain,
                    lis[i] + lds[i] - 1
                );
            }
        }

        return n - maxMountain;
    }
}
