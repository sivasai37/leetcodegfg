
import java.util.*;

class Solution {
    public int longestStrChain(String[] words) {

        int n = words.length;

        // Sort according to string length
        Arrays.sort(words, (a, b) -> a.length() - b.length());

        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        int maxLen = 1;

        // Two nested loops
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (words[j].length() + 1 == words[i].length()
                    && isPredecessor(words[j], words[i])) {

                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }

            maxLen = Math.max(maxLen, dp[i]);
        }

        return maxLen;
    }

    boolean isPredecessor(String shorter, String longer) {

        int i = 0;
        int j = 0;

        while (i < shorter.length() && j < longer.length()) {

            if (shorter.charAt(i) == longer.charAt(j)) {
                i++;
                j++;
            } else {
                j++;
            }
        }

        return i == shorter.length();
    }
}
