class Solution {
    public long elevatorRequests(int n, int start, int[] requests) {
        // Deduplicate requests + start and sort them.
        int[] tmp = new int[requests.length + 1];
        System.arraycopy(requests, 0, tmp, 0, requests.length);
        tmp[requests.length] = start;
        Arrays.sort(tmp);

        int m = 0;
        for (int i = 0; i < tmp.length; i++) {
            if (i == 0 || tmp[i] != tmp[i - 1]) {
                tmp[m++] = tmp[i];
            }
        }
        int[] floors = Arrays.copyOf(tmp, m);

        int s = Arrays.binarySearch(floors, start);
        final long INF = Long.MAX_VALUE / 4;

        // dp[l][r][0] = min penalty covering [l, r], ending at floors[l]
        // dp[l][r][1] = min penalty covering [l, r], ending at floors[r]
        long[][][] dp = new long[m][m][2];
        for (int l = 0; l < m; l++) {
            for (int r = 0; r < m; r++) {
                dp[l][r][0] = INF;
                dp[l][r][1] = INF;
            }
        }
        dp[s][s][0] = 0;
        dp[s][s][1] = 0;

        // Expand intervals [l, r] containing s by growing either left or right.
        for (int len = 1; len < m; len++) {
            for (int l = 0; l + len - 1 < m; l++) {
                int r = l + len - 1;
                if (r < s || l > s) {
                    continue;
                }
                long rem = (long) l + (m - 1 - r);
                if (rem == 0) {
                    continue;
                }

                long atL = dp[l][r][0];
                long atR = dp[l][r][1];

                if (l > 0) {
                    long distL = floors[l] - floors[l - 1];
                    long distR = floors[r] - floors[l - 1];
                    long cand = Math.min(atL + rem * distL, atR + rem * distR);
                    if (cand < dp[l - 1][r][0]) {
                        dp[l - 1][r][0] = cand;
                    }
                }

                if (r + 1 < m) {
                    long distL = floors[r + 1] - floors[l];
                    long distR = floors[r + 1] - floors[r];
                    long cand = Math.min(atL + rem * distL, atR + rem * distR);
                    if (cand < dp[l][r + 1][1]) {
                        dp[l][r + 1][1] = cand;
                    }
                }
            }
        }

        return Math.min(dp[0][m - 1][0], dp[0][m - 1][1]);
    }
}