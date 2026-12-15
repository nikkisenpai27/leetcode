class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> result = new ArrayList<>();
        int m = land.length;
        int n = land[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // A cell is the top-left corner of a farmland group if:
                // - it is farmland (1)
                // - its left neighbor (if any) is not farmland
                // - its upper neighbor (if any) is not farmland
                if (land[i][j] == 1 && 
                    (j == 0 || land[i][j - 1] == 0) && 
                    (i == 0 || land[i - 1][j] == 0)) {
                    
                    // Find the bottom-right corner
                    int x = i;
                    int y = j;
                    
                    // Extend downward
                    while (x + 1 < m && land[x + 1][j] == 1) {
                        x++;
                    }
                    
                    // Extend rightward
                    while (y + 1 < n && land[x][y + 1] == 1) {
                        y++;
                    }
                    
                    result.add(new int[]{i, j, x, y});
                }
            }
        }
        
        return result.toArray(new int[result.size()][]);
    }
}