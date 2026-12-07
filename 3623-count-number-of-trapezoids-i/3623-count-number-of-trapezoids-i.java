class Solution {
    public int countTrapezoids(int[][] points) {
        long MOD = 1_000_000_007L;
        java.util.HashMap<Integer, Long> map = new java.util.HashMap<>();
        
        // Count points per y-coordinate
        for (int[] p : points) {
            map.put(p[1], map.getOrDefault(p[1], 0L) + 1);
        }
        
        java.util.ArrayList<Long> segments = new java.util.ArrayList<>();
        for (long count : map.values()) {
            if (count >= 2) {
                segments.add((count * (count - 1) / 2) % MOD);
            }
        }
        
        long sum = 0, ans = 0;
        for (long seg : segments) {
            ans = (ans + seg * sum) % MOD;  // Pair with all previous levels
            sum = (sum + seg) % MOD;         // Add current to running total
        }
        
        return (int) ans;
    }
}