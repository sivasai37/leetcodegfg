
class Solution {
    public int makeTheIntegerZero(int num1, int num2) {

        for (int k = 1; k <= 1000000; k++) {
            long x = (long) num1 - (long) k * num2;
            // Minimum powers required <= k
            // Maximum powers possible >= k
            if (x >= k && Long.bitCount(x) <= k) {
                return k;
            }
        }

        return -1;
    }
}
