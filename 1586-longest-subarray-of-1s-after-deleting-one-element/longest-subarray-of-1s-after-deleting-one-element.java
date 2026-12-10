class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = 0;
        int len = 0;
        int zer = 0;
        while (n > i) {
            if (nums[i] == 0) {
                zer++;
            }
            while (zer > 1) {
                if (nums[j] == 0) {
                    zer--;
                }
                j++;
            }
            len = Math.max(i-j,len);
            i++;
        }
        return len;
    }
}