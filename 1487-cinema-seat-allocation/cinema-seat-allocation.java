
import java.util.*;

class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {

        HashMap<Integer, HashSet<Integer>> map = new HashMap<>();

        // Store reserved seats row-wise
        for (int i = 0; i < reservedSeats.length; i++) {

            int row = reservedSeats[i][0];
            int seat = reservedSeats[i][1];

            map.putIfAbsent(row, new HashSet<>());
            map.get(row).add(seat);
        }

        int ans = (n - map.size()) * 2;

        // Process only occupied rows
        for (int row : map.keySet()) {

            HashSet<Integer> seats = map.get(row);

            boolean left = true;
            boolean middle = true;
            boolean right = true;

            // Check seats 2,3,4,5
            for (int s = 2; s <= 5; s++) {
                if (seats.contains(s)) {
                    left = false;
                    break;
                }
            }

            // Check seats 4,5,6,7
            for (int s = 4; s <= 7; s++) {
                if (seats.contains(s)) {
                    middle = false;
                    break;
                }
            }

            // Check seats 6,7,8,9
            for (int s = 6; s <= 9; s++) {
                if (seats.contains(s)) {
                    right = false;
                    break;
                }
            }

            if (left && right) {
                ans += 2;
            }
            else if (left || middle || right) {
                ans += 1;
            }
        }

        return ans;
    }
}
