import java.util.Arrays;

class Solution {
    public String[] createGrid(int m, int n, int k) {
        if (m == 1 || n == 1) {
            if (k != 1) {
                return new String[0];
            }
            String[] ans = new String[m];
            if (m == 1) {
                char[] row = new char[n];
                Arrays.fill(row, '.');
                ans[0] = new String(row);
            } else {
                Arrays.fill(ans, ".");
            }
            return ans;
        }

        if (m == 2) {
            if (k > n) {
                return new String[0];
            }
            char[][] g = new char[2][n];
            Arrays.fill(g[0], '.');
            Arrays.fill(g[1], '.');
            if (k < n) {
                g[0][k] = '#';
            }
            return new String[]{new String(g[0]), new String(g[1])};
        }

        if (n == 2) {
            if (k > m) {
                return new String[0];
            }
            char[][] g = new char[m][2];
            for (int i = 0; i < m; i++) {
                Arrays.fill(g[i], '.');
            }
            if (k < m) {
                g[k][0] = '#';
            }
            String[] ans = new String[m];
            for (int i = 0; i < m; i++) {
                ans[i] = new String(g[i]);
            }
            return ans;
        }

        char[][] g = new char[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(g[i], '#');
        }

        String[] gadget;
        if (k == 1) {
            gadget = new String[]{".#.", ".#.", "..."};
        } else if (k == 2) {
            gadget = new String[]{"..#", "#..", "..."};
        } else if (k == 3) {
            gadget = new String[]{".#.", "...", "..."};
        } else {
            gadget = new String[]{"..#", "...", "#.."};
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                g[i][j] = gadget[i].charAt(j);
            }
        }

        for (int j = 2; j < n; j++) {
            g[2][j] = '.';
        }
        for (int i = 2; i < m; i++) {
            g[i][n - 1] = '.';
        }

        String[] ans = new String[m];
        for (int i = 0; i < m; i++) {
            ans[i] = new String(g[i]);
        }
        return ans;
    }
}