class Solution {
    public int minimumCardPickup(int[] cards) {

        HashMap<Integer, List<Integer>> hm = new HashMap<>();

        int min = Integer.MAX_VALUE;

        for (int i = 0; i < cards.length; i++) {

            hm.putIfAbsent(cards[i], new ArrayList<>());

            hm.get(cards[i]).add(i);
        }

        for (int key : hm.keySet()) {

            List<Integer> list = hm.get(key);

            for (int i = 1; i < list.size(); i++) {

                int diff = list.get(i) - list.get(i - 1) + 1;

                min = Math.min(min, diff);
            }
        }

        return min == Integer.MAX_VALUE ? -1 : min;
    }
}