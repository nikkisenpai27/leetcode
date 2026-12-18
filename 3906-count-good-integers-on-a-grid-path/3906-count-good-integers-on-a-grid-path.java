class Solution {
    private boolean[] key;
    private String s;
    private long[][] memo;

    public long countGoodIntegersOnPath(long l, long r, String directions) {
        key = new boolean[16];
        int row = 0, col = 0;
        key[0] = true;

        for (int i = 0; i < directions.length(); i++) {
            if (directions.charAt(i) == 'D') {
                row++;
            } else {
                col++;
            }
            key[row * 4 + col] = true;
        }

        return calc(r) - calc(l - 1);
    }

    private long calc(long x) {
        if (x < 0) {
            return 0;
        }

        String digits = Long.toString(x);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16 - digits.length(); i++) {
            sb.append('0');
        }
        s = sb.append(digits).toString();

        memo = new long[16][10];
        for (long[] row : memo) {
            Arrays.fill(row, -1);
        }

        return dfs(0, 0, true);
    }

    private long dfs(int pos, int last, boolean lim) {
        if (pos == 16) {
            return 1;
        }
        if (!lim && memo[pos][last] != -1) {
            return memo[pos][last];
        }

        int start = key[pos] ? last : 0;
        int end = lim ? (s.charAt(pos) - '0') : 9;
        long res = 0;

        for (int d = start; d <= end; d++) {
            int nextLast = key[pos] ? d : last;
            res += dfs(pos + 1, nextLast, lim && (d == end));
        }

        if (!lim) {
            memo[pos][last] = res;
        }
        return res;
    }
}