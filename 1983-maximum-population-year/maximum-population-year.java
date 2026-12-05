
class Solution {
    public int maximumPopulation(int[][] logs) {

        int[] diff = new int[2051];

        // Step 1: Difference Array
        for (int i = 0; i < logs.length; i++) {

            int birth = logs[i][0];
            int death = logs[i][1];

            diff[birth]++;
            diff[death]--;
        }

        // Step 2: Prefix Sum
        int population = 0;
        int maxPopulation = 0;
        int answer = 1950;

        for (int year = 1950; year <= 2050; year++) {

            population += diff[year];

            if (population > maxPopulation) {
                maxPopulation = population;
                answer = year;
            }
        }

        return answer;
    }
}
