
import java.util.*;

class Solution {
    public int minimumRounds(int[] tasks) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Calculate frequencies
        for (int task : tasks) {
            map.put(task, map.getOrDefault(task, 0) + 1);
        }

        int rounds = 0;

        // Step 2: Calculate minimum rounds
        for (int freq : map.values()) {

            // Cannot complete a single task
            if (freq == 1) {
                return -1;
            }

            // Minimum rounds
            rounds += (freq + 2) / 3;
        }

        return rounds;
    }
}
