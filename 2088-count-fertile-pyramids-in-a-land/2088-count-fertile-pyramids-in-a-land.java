class Solution {
    public int countPyramids(int[][] grid) {
        int[][] reversedGrid = new int[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                reversedGrid[grid.length - 1 - i][j] = grid[i][j];
            }
        }
        return helper(grid) + helper(reversedGrid);
    }

    private int helper(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int count = 0;

        // Initialize the bottom row
        for (int j = 0; j < n; j++) {
            dp[m - 1][j] = grid[m - 1][j];
        }

        // Build DP table from bottom to top
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                } else {
                    // Check boundaries for left and right children
                    int left = (j > 0) ? dp[i + 1][j - 1] : 0;
                    int right = (j < n - 1) ? dp[i + 1][j + 1] : 0;
                    int down = dp[i + 1][j];

                    dp[i][j] = 1 + Math.min(left, Math.min(right, down));
                    // Add number of pyramids with height > 1
                    count += dp[i][j] - 1;
                }
            }
        }
        return count;
    }
}