class Solution {
    public long maxArea(int[][] coords) {
        long ans = calc(coords);
        // Swap x and y to reuse the same logic for horizontal bases
        for (int[] c : coords) {
            int tmp = c[0];
            c[0] = c[1];
            c[1] = tmp;
        }
        ans = Math.max(ans, calc(coords));
        return ans > 0 ? ans : -1;
    }

    private long calc(int[][] coords) {
        int minX = Integer.MAX_VALUE, maxX = 0;
        Map<Integer, Integer> minYForX = new HashMap<>();
        Map<Integer, Integer> maxYForX = new HashMap<>();

        for (int[] c : coords) {
            int x = c[0], y = c[1];
            minX = Math.min(minX, x);
            maxX = Math.max(maxX, x);
            
            if (minYForX.containsKey(x)) {
                minYForX.put(x, Math.min(minYForX.get(x), y));
                maxYForX.put(x, Math.max(maxYForX.get(x), y));
            } else {
                minYForX.put(x, y);
                maxYForX.put(x, y);
            }
        }

        long ans = 0;
        for (Map.Entry<Integer, Integer> e : minYForX.entrySet()) {
            int x = e.getKey();
            int base = maxYForX.get(x) - e.getValue();
            long height = Math.max(maxX - x, x - minX);
            ans = Math.max(ans, (long) base * height);
        }
        return ans;
    }
}