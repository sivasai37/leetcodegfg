class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int l =0,r=0;
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        int maxsum = 0;
        int sum =0;
        while(n>r){
          if(!set.contains(nums[r])){
              set.add(nums[r]);
              sum += nums[r];
              r++;
          }else{
              while(set.contains(nums[r])){
                  sum -= nums[l];
                  set.remove(nums[l]);
                  l++;  
              }
          }
         maxsum = Math.max(sum,maxsum);  
        }
        return maxsum;
    }
}