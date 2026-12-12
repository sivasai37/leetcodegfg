
import java.util.*;

class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {

        int len = reservedSeats.length;

        HashMap<Integer, HashSet<Integer>> hm = new HashMap<>();

        for (int i = 0; i < len; i++) {
            hm.putIfAbsent(reservedSeats[i][0], new HashSet<>());
            hm.get(reservedSeats[i][0]).add(reservedSeats[i][1]);
        }

        int ans = (n - hm.size()) * 2;

        for (int x : hm.keySet()) {

            boolean l = true;
            boolean m = true;
            boolean r = true;

            for (int s = 2; s <= 5; s++) {
                if (hm.get(x).contains(s)) {
                    l = false;
                    break;
                }
            }

            for (int s = 4; s <= 7; s++) {
                if (hm.get(x).contains(s)) {
                    m = false;
                    break;
                }
            }

            for (int s = 6; s <= 9; s++) {
                if (hm.get(x).contains(s)) {
                    r = false;
                    break;
                }
            }

            if (l && r && m) {
                ans += 2;
            } else if (l || m || r) {
                ans += 1;
            }
        }

        return ans;
    }
}
