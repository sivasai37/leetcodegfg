
class Solution {
    public int bestClosingTime(String customers) {

        int n = customers.length();

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        // Build Prefix N array
        if (customers.charAt(0) == 'N') {
            prefix[0] = 1;
        }

        for (int i = 1; i < n; i++) {

            prefix[i] = prefix[i - 1];

            if (customers.charAt(i) == 'N') {
                prefix[i]++;
            }
        }

        // Build Suffix Y array
        if (customers.charAt(n - 1) == 'Y') {
            suffix[n - 1] = 1;
        }

        for (int i = n - 2; i >= 0; i--) {

            suffix[i] = suffix[i + 1];

            if (customers.charAt(i) == 'Y') {
                suffix[i]++;
            }
        }

        int minPenalty = Integer.MAX_VALUE;
        int ans = 0;

        // Check every possible closing hour
        for (int i = 0; i <= n; i++) {

            int penalty = 0;

            if (i == 0) {
                penalty = suffix[0];
            }
            else if (i == n) {
                penalty = prefix[n - 1];
            }
            else {
                penalty = prefix[i - 1] + suffix[i];
            }

            if (penalty < minPenalty) {
                minPenalty = penalty;
                ans = i;
            }
        }

        return ans;
    }
}
