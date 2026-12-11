class Solution {

    public int[] numsSameConsecDiff(int n, int k) {

        List<Integer> res = new ArrayList<>();

      
        for (int i = 1; i <= 9; i++) {
            func(i, n, k, 1, res);
        }

        return res.stream()
                   .mapToInt(Integer::intValue)
                   .toArray();
    }

    void func(int num, int n, int k, int len, List<Integer> res) {

       
        if (len == n) {
            res.add(num);
            return;
        }
        int last = num % 10;
        for (int i = 0; i <= 9; i++) {
            if (Math.abs(last - i) == k) {
                func(num * 10 + i, n, k, len + 1, res);
            }
        }
    }
}