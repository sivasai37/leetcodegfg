class Solution {
    Integer[] dp;
    public int jump(int[] nums) {
        
        int n = nums.length;

        dp = new Integer[n];
        return func(0,nums);
    }
    int func(int ind,int[] nums){
        if(ind>=nums.length-1) return 0;
        if(dp[ind]!=null) return dp[ind];

        int val = 100000;
        for(int j = 1;j<=nums[ind];j++){
            int ans = 1 + func(ind+j,nums);
            val = Math.min(val,ans);
        }
        return dp[ind] = val;
    }
}