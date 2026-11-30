function lenOfVDiagonal(grid: number[][]): number {
    const m = grid.length;
    const n = grid[0].length;
    // Directions: ↘, ↙, ↖, ↗ (Clockwise order)
    const dirs = [[1, 1], [1, -1], [-1, -1], [-1, 1]];

    // Use a flat Int8Array for memoization to speed up memory access
    // Dimensions: m * n * 4 directions * 2 turn states
    // Value -1 means unvisited. Max length is 500, fits in Int16Array (or even Int8Array if we are careful)
    const memo = new Int16Array(m * n * 4 * 2).fill(-1);

    const getNextValue = (val: number): number => {
        if (val === 1) return 2;
        if (val === 2) return 0;
        return 2; // val === 0
    };

    const dfs = (i: number, j: number, dir: number, canTurn: number): number => {
        // Generate a unique index for the memo array
        const idx = ((i * n + j) * 4 + dir) * 2 + canTurn;
        if (memo[idx] !== -1) {
            return memo[idx];
        }

        const currentVal = grid[i][j];
        const nextVal = getNextValue(currentVal);
        let maxLen = 1;

        // 1. Go straight
        const [di, dj] = dirs[dir];
        const ni = i + di;
        const nj = j + dj;
        if (ni >= 0 && ni < m && nj >= 0 && nj < n && grid[ni][nj] === nextVal) {
            maxLen = Math.max(maxLen, 1 + dfs(ni, nj, dir, canTurn));
        }

        // 2. Turn clockwise (only if canTurn === 1)
        if (canTurn === 1) {
            const nextDir = (dir + 1) % 4;
            const [ndi, ndj] = dirs[nextDir];
            const ti = i + ndi;
            const tj = j + ndj;
            if (ti >= 0 && ti < m && tj >= 0 && tj < n && grid[ti][tj] === nextVal) {
                maxLen = Math.max(maxLen, 1 + dfs(ti, tj, nextDir, 0));
            }
        }

        memo[idx] = maxLen;
        return maxLen;
    };

    let ans = 0;

    // Find all 1s and try all 4 directions
    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            if (grid[i][j] === 1) {
                for (let dir = 0; dir < 4; dir++) {
                    ans = Math.max(ans, dfs(i, j, dir, 1));
                }
            }
        }
    }

    return ans;
}