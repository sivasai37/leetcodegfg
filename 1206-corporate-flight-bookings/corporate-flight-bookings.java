
class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {

        int[] diff = new int[n + 2];

        for (int i = 0; i < bookings.length; i++) {

            int l = bookings[i][0];
            int r = bookings[i][1];
            int seats = bookings[i][2];

            diff[l] += seats;
            diff[r + 1] -= seats;
        }

        int[] ans = new int[n];
        int books = 0;

        for (int i = 1; i <= n; i++) {

            books += diff[i];
            ans[i - 1] = books;
        }

        return ans;
    }
}
