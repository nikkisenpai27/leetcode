class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // need[i] = bitmask of all nodes that must be processed before node i
        int[] need = new int[n];
        for (int[] e : edges) {
            need[e[1]] |= (1 << e[0]);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0; // no nodes processed, profit = 0

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1; // next 1-based position

            for (int i = 0; i < n; i++) {
                // Skip if node i is already processed
                if ((mask & (1 << i)) != 0) continue;
                // Check if all prerequisites of node i are satisfied
                if ((mask & need[i]) != need[i]) continue;

                int newMask = mask | (1 << i);
                int newProfit = dp[mask] + score[i] * pos;
                if (newProfit > dp[newMask]) {
                    dp[newMask] = newProfit;
                }
            }
        }

        return dp[totalMasks - 1];
    }
}