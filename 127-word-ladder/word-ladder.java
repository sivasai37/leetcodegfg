class Pair {
        String s;
        int dis;

        Pair(String s, int dis) {
            this.s = s;
            this.dis = dis;
        }
    }

class Solution {
    public int ladderLength(String beginWord, String endWord,
                            List<String> wordList) {

        HashSet<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord)) {
            return 0;
        }

        Queue<Pair> q = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();

        q.add(new Pair(beginWord, 1));
        visited.add(beginWord);

        while (!q.isEmpty()) {
            Pair p = q.poll();

            String s = p.s;
            int d = p.dis;

            if (s.equals(endWord)) {
                return d;
            }

            for (int i = 0; i < s.length(); i++) {
                char[] arr = s.toCharArray();
                char org = arr[i];

                for (char c = 'a'; c <= 'z'; c++) {
                    if (c == org) {
                        continue;
                    }

                    arr[i] = c;
                    String newString = new String(arr);

                    if (set.contains(newString)
                            && !visited.contains(newString)) {

                        visited.add(newString);
                        q.add(new Pair(newString, d + 1));
                    }
                }
            }
        }

        return 0;
    }
}