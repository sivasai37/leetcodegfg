
import java.util.*;

class Solution {

    HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
    HashSet<Integer> visited = new HashSet<>();

    void dfs(int node) {

        visited.add(node);

        for (int next : map.get(node)) {
            if (!visited.contains(next)) {
                dfs(next);
            }
        }
    }

    public int minOperations(int[] nums) {

        int n = nums.length;

        // Compare symmetric elements
        for (int i = 0; i < n / 2; i++) {

            int a = nums[i];
            int b = nums[n - 1 - i];

            if (a != b) {

                map.putIfAbsent(a, new ArrayList<>());
                map.putIfAbsent(b, new ArrayList<>());

                map.get(a).add(b);
                map.get(b).add(a);
            }
        }

        // Count connected components
        int components = 0;

        for (int node : map.keySet()) {

            if (!visited.contains(node)) {
                dfs(node);
                components++;
            }
        }

        // Minimum operations
        return map.size() - components;
    }
}
