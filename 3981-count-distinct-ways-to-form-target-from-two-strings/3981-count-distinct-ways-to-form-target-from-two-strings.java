class Solution {
    private static final int MOD = 1_000_000_007;

    public int interleaveCharacters(String word1, String word2, String target) {
        int n1 = word1.length();
        int n2 = word2.length();
        int m = target.length();

        // dp[i][j][mask]: ways to match target[k:] starting from (i, j) with bitmask
        // mask bit 0 (1) -> used word1, bit 1 (2) -> used word2
        int[][][] dp = new int[n1 + 1][n2 + 1][4];
        for (int i = 0; i <= n1; i++) {
            for (int j = 0; j <= n2; j++) {
                dp[i][j][3] = 1;
            }
        }

        for (int k = m - 1; k >= 0; k--) {
            char req = target.charAt(k);
            int[][][] next = new int[n1 + 1][n2 + 1][4];

            // suf1[i][j][mask] = sum_{ni >= i, word1[ni] == req} dp[ni + 1][j][mask | 1]
            int[][][] suf1 = new int[n1 + 1][n2 + 1][4];
            for (int i = n1 - 1; i >= 0; i--) {
                boolean match = word1.charAt(i) == req;
                for (int j = 0; j <= n2; j++) {
                    for (int mask = 0; mask < 4; mask++) {
                        long val = suf1[i + 1][j][mask];
                        if (match) {
                            val += dp[i + 1][j][mask | 1];
                        }
                        suf1[i][j][mask] = (int) (val % MOD);
                    }
                }
            }

            // suf2[i][j][mask] = sum_{nj >= j, word2[nj] == req} dp[i][nj + 1][mask | 2]
            int[][][] suf2 = new int[n1 + 1][n2 + 1][4];
            for (int j = n2 - 1; j >= 0; j--) {
                boolean match = word2.charAt(j) == req;
                for (int i = 0; i <= n1; i++) {
                    for (int mask = 0; mask < 4; mask++) {
                        long val = suf2[i][j + 1][mask];
                        if (match) {
                            val += dp[i][j + 1][mask | 2];
                        }
                        suf2[i][j][mask] = (int) (val % MOD);
                    }
                }
            }

            for (int i = 0; i <= n1; i++) {
                for (int j = 0; j <= n2; j++) {
                    for (int mask = 0; mask < 4; mask++) {
                        long ways = (long) suf1[i][j][mask] + suf2[i][j][mask];
                        next[i][j][mask] = (int) (ways % MOD);
                    }
                }
            }

            dp = next;
        }

        return dp[0][0][0];
    }
}