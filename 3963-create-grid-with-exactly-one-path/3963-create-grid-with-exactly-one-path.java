class Solution {
    public String[] createGrid(int m, int n) {
        char[][] grid = new char[m][n];
        
        // Fill everything with '#'
        for (int i = 0; i < m; i++) {
            Arrays.fill(grid[i], '#');
        }
        
        // Keep top row free (path goes right)
        for (int j = 0; j < n; j++) {
            grid[0][j] = '.';
        }
        
        // Keep rightmost column free (path goes down)
        for (int i = 0; i < m; i++) {
            grid[i][n - 1] = '.';
        }
        
        String[] result = new String[m];
        for (int i = 0; i < m; i++) {
            result[i] = new String(grid[i]);
        }
        return result;
    }
}