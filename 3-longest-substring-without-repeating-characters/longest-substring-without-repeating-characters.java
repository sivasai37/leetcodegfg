class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        HashSet<Character> set = new HashSet<>();
        int j = 0;
        int max = 0;

        for(int i=0;i<n;i++){
             char c = s.charAt(i);
             if(!set.contains(c)){
                set.add(c);
                max = Math.max(i-j+1,max);
             }else{
                while(set.contains(c)){
                    set.remove(s.charAt(j));
                    j++;
                }
                set.add(c);
             }
        }
        return max;
    }
}