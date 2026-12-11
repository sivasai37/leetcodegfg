class Solution {

    public String getHappyString(int n, int k) {

        List<String> res = new ArrayList<>();
        char[] arr = {'a','b','c'};

        func(n, res, new StringBuilder(), arr);

        if(res.size() < k) return "";
        return res.get(k-1);
    }

    void func(int n, List<String> res, StringBuilder curr, char[] arr){

        if(curr.length() == n){
            res.add(curr.toString());
            return;
        }

        for(int i = 0; i < arr.length; i++){

            if(curr.length() > 0 && curr.charAt(curr.length()-1) == arr[i])
                continue;

            curr.append(arr[i]);
            func(n, res, curr, arr);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}