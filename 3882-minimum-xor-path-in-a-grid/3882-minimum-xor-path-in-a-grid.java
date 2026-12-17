class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        final int MX = 1024;                     // all possible XORs are in [0, 1023]

        // f[i][j][k] = true  ⇔  cell (i,j) is reachable with path-XOR == k
        boolean[][][] f = new boolean[m][n][MX];
        f[0][0][grid[0][0]] = true;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) continue;   // already initialised

                int x = grid[i][j];
                for (int k = 0; k < MX; k++) {
                    // come from above
                    if (i > 0 && f[i - 1][j][k ^ x]) {
                        f[i][j][k] = true;
                    }
                    // come from left
                    if (j > 0 && f[i][j - 1][k ^ x]) {
                        f[i][j][k] = true;
                    }
                }
            }
        }

        // find the smallest reachable XOR at the destination
        for (int k = 0; k < MX; k++) {
            if (f[m - 1][n - 1][k]) {
                return k;
            }
        }
        return 0;   // never reached (there is always at least one path)
    }
}