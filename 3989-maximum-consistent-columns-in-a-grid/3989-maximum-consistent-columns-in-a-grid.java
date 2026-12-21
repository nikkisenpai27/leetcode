class Solution {
    public int maxConsistentColumns(int[][] grid, int limit) {
        int m = grid.length;
        int n = grid[0].length;
        int[] dp = new int[n];
        int ans = 1;

        for (int b = 0; b < n; b++) {
            dp[b] = 1;
            for (int a = 0; a < b; a++) {
                if (dp[a] + 1 <= dp[b]) {
                    continue;
                }
                if (isCompatible(grid, a, b, m, limit)) {
                    dp[b] = dp[a] + 1;
                }
            }
            if (dp[b] > ans) {
                ans = dp[b];
            }
        }

        return ans;
    }

    private boolean isCompatible(int[][] grid, int a, int b, int m, int limit) {
        for (int i = 0; i < m; i++) {
            if (Math.abs(grid[i][b] - grid[i][a]) > limit) {
                return false;
            }
        }
        return true;
    }
}