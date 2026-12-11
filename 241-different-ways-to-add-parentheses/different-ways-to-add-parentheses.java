
class Solution {

    Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        return solve(expression);
    }

    List<Integer> solve(String exp) {

        // Step 1: Check memoization
        if (memo.containsKey(exp)) {
            return memo.get(exp);
        }

        List<Integer> res = new ArrayList<>();

        // Step 2: Split at every operator
        for (int i = 0; i < exp.length(); i++) {

            char ch = exp.charAt(i);

            if (ch == '+' || ch == '-' || ch == '*') {

                String left = exp.substring(0, i);
                String right = exp.substring(i + 1);

                // Step 3: Recursively solve both parts
                List<Integer> leftResults = solve(left);
                List<Integer> rightResults = solve(right);

                // Step 4: Combine all possible results
                for (int a : leftResults) {
                    for (int b : rightResults) {

                        if (ch == '+') {
                            res.add(a + b);
                        }
                        else if (ch == '-') {
                            res.add(a - b);
                        }
                        else {
                            res.add(a * b);
                        }
                    }
                }
            }
        }

        // Step 5: Base case - expression is a number
        if (res.isEmpty()) {
            res.add(Integer.parseInt(exp));
        }

        // Step 6: Store the result
        memo.put(exp, res);

        return res;
    }
}
