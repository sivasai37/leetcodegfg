
import java.util.*;

class Solution {
    public int minimumOperations(int[] nums, int start, int goal) {

        Queue<int[]> q = new LinkedList<>();
        boolean[] visited = new boolean[1001];

        q.offer(new int[]{start, 0});
        visited[start] = true;

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int x = curr[0];
            int steps = curr[1];

            for (int num : nums) {

                int[] next = {
                    x + num,
                    x - num,
                    x ^ num
                };

                for (int val : next) {

                    // Check goal first
                    if (val == goal) {
                        return steps + 1;
                    }

                    // Continue BFS only within valid range
                    if (val >= 0 && val <= 1000 &&
                        !visited[val]) {

                        visited[val] = true;

                        q.offer(new int[]{val, steps + 1});
                    }
                }
            }
        }

        return -1;
    }
}
