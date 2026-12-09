class Solution {
    public String removeDuplicates(String s, int k) {
        int n = s.length();
        int[] count = new int[n];
        char[] chars = new char[n];
        int top = -1;

        for (char ch : s.toCharArray()) {
            if (top >= 0 && chars[top] == ch) {
                count[top]++;
            } else {
                top++;
                chars[top] = ch;
                count[top] = 1;
            }

            if (count[top] == k) {
                top--;
            }
        }
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i <= top; i++) {
            for (int j = 0; j < count[i]; j++) {
                ans.append(chars[i]);
            }
        }

        return ans.toString();

    }
}