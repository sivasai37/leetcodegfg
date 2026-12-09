
import java.util.*;

class Solution {
    public int minSubarray(int[] nums, int p) {

        int n = nums.length;

        long ps = 0;
        long ts = 0;

        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int x : nums) {
            ts += x;
        }

        int tar = (int)(ts % p);

        if (tar == 0) return 0;

        hm.put(0, -1);

        int len = n;

        for (int i = 0; i < n; i++) {

            ps += nums[i];

            int rem = (int)(ps % p);

            int req = (rem - tar + p) % p;

            if (hm.containsKey(req)) {
                len = Math.min(i - hm.get(req), len);
            }

            hm.put(rem, i);
        }

        return len == n ? -1 : len;
    }
}
