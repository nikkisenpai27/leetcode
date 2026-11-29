function minimumOperations(grid: number[][]): number {
    const m = grid.length;
    const n = grid[0].length;
    let ans = 0;

    // Process each column independently
    for (let j = 0; j < n; j++) {
        // Starting from the second row, ensure each element is strictly greater than the previous row
        for (let i = 1; i < m; i++) {
            if (grid[i][j] <= grid[i - 1][j]) {
                // Increment to previous row value + 1, record the operations
                ans += grid[i - 1][j] + 1 - grid[i][j];
                grid[i][j] = grid[i - 1][j] + 1;
            }
        }
    }

    return ans;
}