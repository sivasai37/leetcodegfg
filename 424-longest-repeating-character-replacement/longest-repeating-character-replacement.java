class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int maxFreq = 0;
        int j = 0;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            freq[c - 'A']++;
            maxFreq = Math.max(freq[c - 'A'], maxFreq);
            if (((i - j + 1) - maxFreq) > k) {
                char ch = s.charAt(j);
                freq[ch - 'A']--;
                j++;
            }
            maxLen = Math.max(i - j + 1, maxLen);
        }
        return maxLen;
    }
}