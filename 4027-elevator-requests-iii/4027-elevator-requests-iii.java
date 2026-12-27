import java.util.Arrays;

class Solution {
    public long elevatorRequests(int n, int start, int[][] requests) {
        int m = requests.length;
        int fullMask = (1 << m) - 1;
        final long INF = Long.MAX_VALUE / 4;

        // dp[mask][i] = earliest completion time for subset `mask`, ending at request i.
        long[][] dp = new long[1 << m][m];
        for (int mask = 0; mask < (1 << m); mask++) {
            Arrays.fill(dp[mask], INF);
        }

        for (int i = 0; i < m; i++) {
            long travel = Math.abs((long) requests[i][1] - start);
            dp[1 << i][i] = Math.max(travel, (long) requests[i][0]);
        }

        for (int mask = 1; mask <= fullMask; mask++) {
            for (int last = 0; last < m; last++) {
                if ((mask & (1 << last)) == 0 || dp[mask][last] == INF) {
                    continue;
                }
                long curTime = dp[mask][last];
                long curFloor = requests[last][1];

                for (int next = 0; next < m; next++) {
                    if ((mask & (1 << next)) != 0) {
                        continue;
                    }
                    int nextMask = mask | (1 << next);
                    long arrival = requests[next][0];
                    long dist = Math.abs((long) requests[next][1] - curFloor);
                    long finishTime = Math.max(curTime + dist, arrival);

                    if (finishTime < dp[nextMask][next]) {
                        dp[nextMask][next] = finishTime;
                    }
                }
            }
        }

        long ans = INF;
        for (int i = 0; i < m; i++) {
            if (dp[fullMask][i] < ans) {
                ans = dp[fullMask][i];
            }
        }
        return ans;
    }
}