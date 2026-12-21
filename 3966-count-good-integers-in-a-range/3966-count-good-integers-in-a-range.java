class Solution {
    private String s;
    private int k;
    private Long[][][][] memo;

    public long goodIntegers(long l, long r, int k) {
        this.k = k;
        return countUpTo(r) - countUpTo(l - 1);
    }

    private long countUpTo(long x) {
        if (x < 0) return 0L;
        this.s = Long.toString(x);
        int m = s.length();
        this.memo = new Long[m][10][2][2];
        return dfs(0, 0, 1, 0);
    }

    private long dfs(int pos, int prev, int tight, int started) {
        if (pos == s.length()) {
            return started == 1 ? 1L : 0L;
        }

        if (memo[pos][prev][tight][started] != null) {
            return memo[pos][prev][tight][started];
        }

        int limit = (tight == 1) ? (s.charAt(pos) - '0') : 9;
        long ways = 0L;

        for (int d = 0; d <= limit; d++) {
            int nextTight = (tight == 1 && d == limit) ? 1 : 0;

            if (started == 0) {
                if (d == 0) {
                    ways += dfs(pos + 1, 0, nextTight, 0);
                } else {
                    ways += dfs(pos + 1, d, nextTight, 1);
                }
            } else {
                if (Math.abs(d - prev) <= k) {
                    ways += dfs(pos + 1, d, nextTight, 1);
                }
            }
        }

        memo[pos][prev][tight][started] = ways;
        return ways;
    }
}