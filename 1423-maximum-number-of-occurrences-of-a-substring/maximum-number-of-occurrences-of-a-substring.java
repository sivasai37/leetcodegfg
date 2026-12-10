class Solution {
    public int maxFreq(String s, int maxLetters, int minSize, int maxSize) {
        int n = s.length();
        int[] freq = new int[26];
        HashMap<String,Integer> hm = new HashMap<>();
        
        int max = 0;

        int i = 0;
        int j = 0;
        int dist = 0;
        while (n > i) {
            char c = s.charAt(i);
            if (freq[c - 'a'] == 0) {
                dist++;
            }
            freq[c - 'a']++;
            if (i - j + 1 > minSize) {
                char ch = s.charAt(j);
                freq[ch-'a']--;
                if(freq[ch-'a']==0){
                    dist--;
                }
                j++;
            }
            if (i - j + 1 == minSize) {
                if (maxLetters >= dist) {
                    String sub = s.substring(j, i + 1);
                    int count = hm.getOrDefault(sub, 0) + 1;
                    hm.put(sub, count);
                    max = Math.max(max, count);
                }
            }
            i++;
        }
        return max;
    }
}