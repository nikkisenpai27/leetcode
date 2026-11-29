function minLength(s: string, numOps: number): number {
    const n = s.length;

    // Helper function to check if a target maximum length `L` is feasible
    const isFeasible = (L: number): boolean => {
        // Special case: if L is 1, the string must become perfectly alternating
        if (L === 1) {
            let flipsNeededForPattern1 = 0; // Pattern starting with '0': 0101...
            for (let i = 0; i < n; i++) {
                const expectedChar = i % 2 === 0 ? '0' : '1';
                if (s[i] !== expectedChar) {
                    flipsNeededForPattern1++;
                }
            }
            // The other pattern (starting with '1') would require n - flipsNeededForPattern1 flips
            const minFlips = Math.min(flipsNeededForPattern1, n - flipsNeededForPattern1);
            return minFlips <= numOps;
        }

        // For L > 1, calculate flips needed to break long runs
        let opsNeeded = 0;
        let currentRunLength = 1;

        for (let i = 1; i < n; i++) {
            if (s[i] === s[i - 1]) {
                currentRunLength++;
            } else {
                // Process the completed run
                // A run of length `len` needs `len / (L + 1)` flips to ensure no segment exceeds L
                opsNeeded += Math.floor(currentRunLength / (L + 1));
                currentRunLength = 1; // Reset for the next run
            }
        }
        // Don't forget the last run
        opsNeeded += Math.floor(currentRunLength / (L + 1));

        return opsNeeded <= numOps;
    };

    // Binary search for the minimum feasible length
    let low = 1;
    let high = n;
    let answer = n;

    while (low <= high) {
        const mid = Math.floor((low + high) / 2);
        if (isFeasible(mid)) {
            answer = mid;      // `mid` is feasible, try to find a smaller one
            high = mid - 1;
        } else {
            low = mid + 1;     // `mid` is not feasible, we need a larger length
        }
    }

    return answer;
}