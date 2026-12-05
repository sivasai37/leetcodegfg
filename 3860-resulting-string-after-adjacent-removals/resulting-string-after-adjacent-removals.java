class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            if (st.isEmpty()) {
                st.push(c);
            } else {
                char top = st.peek();
                if (top == 'a') {
                    if (c == 'z') {
                        st.pop();
                        continue;
                    }
                }
                if (top == 'z') {
                    if (c == 'a') {
                        st.pop();
                        continue;
                    }
                }

                if (Math.abs(c - top) == 1) {
                    st.pop();
                    continue;
                } else {
                    st.push(c);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (char c : st) {
            sb.append(c);
        }
        return sb.toString();
    }

}