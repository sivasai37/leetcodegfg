
import java.util.*;

class Solution {
    public int minimumOperations(int[] nums, int start, int goal) {

        Queue<int[]> q = new LinkedList<>();
        boolean[] vis = new boolean[1001];

        q.offer(new int[] { start, 0 });
        vis[start] = true;

        while (!q.isEmpty()) {

            int[] curr = q.poll();
            int x = curr[0];

            int steps = curr[1];
           

            for (int num : nums) {

                int i = x + num;
                int j = x - num;
                int k = x ^ num;
                if (i == goal || j == goal || k == goal) {
                    return steps + 1;
                }
                if (i >= 0 && 1000 >= i && !vis[i]) {
                    q.add(new int[] { i, steps + 1 });
                    vis[i] = true;
                }
                if (j >= 0 && 1000 >= j && !vis[j]) {
                    q.add(new int[] { j, steps + 1 });
                    vis[j] = true;
                }
                if (k >= 0 && 1000 >= k && !vis[k]) {
                    q.add(new int[] { k, steps + 1 });
                    vis[k] = true;
                }
            }
        }

        return -1;
    }
}
