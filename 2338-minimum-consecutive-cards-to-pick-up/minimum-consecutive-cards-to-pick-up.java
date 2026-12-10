class Solution {
    public int minimumCardPickup(int[] cards) {

        HashMap<Integer, Integer> hm = new HashMap<>();

        int min = Integer.MAX_VALUE;

        for (int i = 0; i < cards.length; i++) {

            if (hm.containsKey(cards[i])) {

                int prev = hm.get(cards[i]);

                min = Math.min(min, i - prev + 1);
            }

            hm.put(cards[i], i);
        }

        return min == Integer.MAX_VALUE ? -1 : min;
    }
}