
class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {

        int n = nums.length;
        int[] ans = new int[n - k + 1];

        int[] freq = new int[101];

        int left = 0;
        int idx = 0;

        for (int right = 0; right < n; right++) {

            // Add incoming element
            freq[nums[right] + 50]++;

            // Maintain window size k
            if (right - left + 1 > k) {
                freq[nums[left] + 50]--;
                left++;
            }

            // Find x-th smallest negative number
            if (right - left + 1 == k) {

                int count = 0;
                ans[idx] = 0;

                for (int i = 0; i < 50; i++) {

                    count += freq[i];

                    if (count >= x) {
                        ans[idx] = i - 50;
                        break;
                    }
                }

                idx++;
            }
        }

        return ans;
    }
}
