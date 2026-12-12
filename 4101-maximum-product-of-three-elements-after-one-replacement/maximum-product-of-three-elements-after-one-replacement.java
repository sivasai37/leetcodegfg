class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
       
        Arrays.sort(nums);
        int zero = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0)
                zero++;
        }
        if (n == 3) {
            if (zero >= 2) {
                return 0;
            }
        }
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
        
        for (int i = 0; i < n; i++) {
               pq.add((long)Math.abs(nums[i]));
        }
        long a = pq.poll();
        long b = pq.poll();
        return a * b * 100000L;
    }
}