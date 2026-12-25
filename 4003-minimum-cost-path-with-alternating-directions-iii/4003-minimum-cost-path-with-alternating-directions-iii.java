class Solution {
    public long minCost(int m, int n, int[][] penalty) {
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        // dist[i][j][p], p=0: next action odd (right/down), p=1: next action even (left/up)
        long[][][] dist = new long[m][n][2];
        for (long[][] row : dist)
            for (long[] cell : row)
                Arrays.fill(cell, Long.MAX_VALUE);

        // PriorityQueue: {cost, i, j, parity}
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));

        dist[0][0][0] = 1; // initial entrance cost
        pq.add(new long[]{1, 0, 0, 0});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long cost = cur[0];
            int i = (int) cur[1], j = (int) cur[2], p = (int) cur[3];

            if (cost != dist[i][j][p]) continue;

            // Wait in place
            long waitCost = cost + penalty[i][j];
            if (waitCost < dist[i][j][p ^ 1]) {
                dist[i][j][p ^ 1] = waitCost;
                pq.add(new long[]{waitCost, i, j, p ^ 1});
            }

            // Move to adjacent cells
            for (int d = 0; d < 4; d++) {
                int ni = i + dirs[d][0];
                int nj = j + dirs[d][1];
                if (ni < 0 || ni >= m || nj < 0 || nj >= n) continue;

                long entry = (long)(ni + 1) * (nj + 1);
                boolean followsRule;
                if (p == 0) { // odd action: right (d=0) or down (d=1) allowed
                    followsRule = (d == 0 || d == 1);
                } else {      // even action: left (d=2) or up (d=3) allowed
                    followsRule = (d == 2 || d == 3);
                }

                long moveCost = cost + entry + (followsRule ? 0 : penalty[i][j]);
                if (moveCost < dist[ni][nj][p ^ 1]) {
                    dist[ni][nj][p ^ 1] = moveCost;
                    pq.add(new long[]{moveCost, ni, nj, p ^ 1});
                }
            }
        }

        return Math.min(dist[m - 1][n - 1][0], dist[m - 1][n - 1][1]);
    }
}