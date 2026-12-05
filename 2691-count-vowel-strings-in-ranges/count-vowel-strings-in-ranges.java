
class Solution {

    public int[] vowelStrings(String[] words, int[][] queries) {

        int n = queries.length;
        int len = words.length;

        int[] pre = new int[len];

        int first = 0;

        String s = words[0];

        char ch1 = s.charAt(0);
        char ch2 = s.charAt(s.length() - 1);

        if (isVowel(ch1) && isVowel(ch2)) {
            first = 1;
        }

        pre[0] = first;

        for (int i = 1; i < len; i++) {

            String str = words[i];

            char start = str.charAt(0);
            char end = str.charAt(str.length() - 1);

            if (isVowel(start) && isVowel(end)) {
                pre[i] = pre[i - 1] + 1;
            } else {
                pre[i] = pre[i - 1];
            }
        }

        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {

            int l = queries[i][0];
            int r = queries[i][1];

            int count = pre[r] - (l > 0 ? pre[l - 1] : 0);

            ans[i] = count;
        }

        return ans;
    }

    private boolean isVowel(char ch) {

        return ch == 'a' || ch == 'e' ||
               ch == 'i' || ch == 'o' ||
               ch == 'u';
    }
}
