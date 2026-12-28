class Solution {
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    private static class State {
        int cost, r, c, turns, dir;

        State(int cost, int r, int c, int turns, int dir) {
            this.cost = cost;
            this.r = r;
            this.c = c;
            this.turns = turns;
            this.dir = dir;
        }
    }

    public int minCost(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        if (m == 1 && n == 1) {
            return grid[0][0];
        }

        final int INF = Integer.MAX_VALUE / 2;
        int[][][][] dist = new int[m][n][k + 1][5];
        for (int[][][] a : dist) {
            for (int[][] b : a) {
                for (int[] c : b) {
                    Arrays.fill(c, INF);
                }
            }
        }

        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingInt(s -> s.cost));
        dist[0][0][0][4] = grid[0][0];
        pq.offer(new State(grid[0][0], 0, 0, 0, 4));

        while (!pq.isEmpty()) {
            State cur = pq.poll();
            if (cur.cost > dist[cur.r][cur.c][cur.turns][cur.dir]) {
                continue;
            }
            if (cur.r == m - 1 && cur.c == n - 1) {
                return cur.cost;
            }

            for (int nd = 0; nd < 4; nd++) {
                int nr = cur.r + DR[nd];
                int nc = cur.c + DC[nd];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                int nextTurns = cur.turns + ((cur.dir != 4 && cur.dir != nd) ? 1 : 0);
                if (nextTurns > k) {
                    continue;
                }

                int nextCost = cur.cost + grid[nr][nc];
                if (nextCost < dist[nr][nc][nextTurns][nd]) {
                    dist[nr][nc][nextTurns][nd] = nextCost;
                    pq.offer(new State(nextCost, nr, nc, nextTurns, nd));
                }
            }
        }

        return -1;
    }
}