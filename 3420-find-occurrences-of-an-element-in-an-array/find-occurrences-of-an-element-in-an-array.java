
import java.util.*;

class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {

        int n = nums.length;

        List<Integer> ls = new ArrayList<>();

        // Store all indices where nums[i] == x
        for (int i = 0; i < n; i++) {
            if (nums[i] == x) {
                ls.add(i);
            }
        }

        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < queries.length; i++) {

            int q = queries[i];

            if (q <= ls.size()) {
                res.add(ls.get(q - 1));
            } else {
                res.add(-1);
            }
        }

        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
