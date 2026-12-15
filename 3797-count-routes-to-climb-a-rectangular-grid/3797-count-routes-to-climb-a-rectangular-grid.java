class Solution {
    private static final long MOD = 1_000_000_007L;

    public int numberOfRoutes(String[] grid, int d) {
        int n = grid.length;
        int m = grid[0].length();

        long[] dp = null;
        for (int i = n - 1; i >= 0; i--) {
            String row = grid[i];
            if (dp == null) {
                // Bottom row: each available cell is a starting point
                long[] init = new long[m];
                Arrays.fill(init, 1);
                dp = transition(init, 0, row, m);
            } else {
                // Move up one row: allowed horizontal offset is floor(sqrt(d^2 - 1))
                int vertRadius = (int) Math.sqrt((double) d * d - 1);
                dp = transition(dp, vertRadius, row, m);
            }
            // Horizontal move within the same row
            dp = transition(dp, d, row, m);
        }

        long result = 0;
        for (long v : dp) {
            result = (result + v) % MOD;
        }
        return (int) result;
    }

    // Use sliding window to compute: for each column j, sum dp[k] for |k - j| <= dist
    private long[] transition(long[] dp, int dist, String row, int m) {
        long[] next = new long[m];
        long window = 0;
        int limit = Math.min(m - 1, dist);

        // Initialize the window for column 0
        for (int k = 0; k <= limit; k++) {
            window += dp[k];
        }
        next[0] = window % MOD;

        // Slide the window
        for (int j = 1; j < m; j++) {
            window = next[j - 1];
            if (j - dist - 1 >= 0) {
                window -= dp[j - dist - 1];
            }
            if (j + dist < m) {
                window += dp[j + dist];
            }
            next[j] = window % MOD;
        }

        // Obstacles are set to 0, and ensure non-negative
        for (int j = 0; j < m; j++) {
            if (row.charAt(j) == '#') {
                next[j] = 0;
            } else {
                next[j] = (next[j] % MOD + MOD) % MOD;
            }
        }
        return next;
    }
}