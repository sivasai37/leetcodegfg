
class Solution {

    Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        return solve(expression);
    }

    List<Integer> solve(String exp) {

       
        if (memo.containsKey(exp)) {
            return memo.get(exp);
        }

        List<Integer> res = new ArrayList<>();

      
        for (int i = 0; i < exp.length(); i++) {

            char ch = exp.charAt(i);

            if (ch == '+' || ch == '-' || ch == '*') {

                String left = exp.substring(0, i);
                String right = exp.substring(i + 1);

            
                List<Integer> leftResults = solve(left);
                List<Integer> rightResults = solve(right);

              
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

    
        if (res.isEmpty()) {
            res.add(Integer.parseInt(exp));
        }

    
        memo.put(exp, res);

        return res;
    }
}
