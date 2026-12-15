class Solution {
    public long minCost(String s, int[] cost) {
        long total = 0;
        long[] charCost = new long[26];  // sum of costs for each letter a-z

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            charCost[idx] += cost[i];
            total += cost[i];
        }

        long maxKeep = 0;
        for (long c : charCost) {
            maxKeep = Math.max(maxKeep, c);
        }

        // Keep the character with the highest total cost, delete the rest
        return total - maxKeep;
    }
}