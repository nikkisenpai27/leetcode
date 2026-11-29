function numberOfSubsequences(nums: number[]): number {
    const n = nums.length;
    const count = new Map<string, number>();
    let ans = 0;

    // Helper to get reduced fraction key: "num/den"
    const gcd = (a: number, b: number): number => {
        while (b !== 0) {
            [a, b] = [b, a % b];
        }
        return a;
    };

    const getKey = (num: number, den: number): string => {
        const g = gcd(num, den);
        return `${num / g}/${den / g}`;
    };

    // Iterate r from index 4 to n-3
    // We need r to be at least 4 so q can be r-2 and p can be < q-1
    // We need r <= n-3 so s can be r+2 and still be < n
    for (let r = 4; r <= n - 3; r++) {
        const q = r - 2; // q is fixed relative to r for the "new" pairs added

        // Add all valid (p, q) pairs where p < q-1 (i.e., p <= q-2)
        // Since q = r-2, p ranges from 0 to q-2 = r-4
        for (let p = 0; p <= q - 2; p++) {
            const key = getKey(nums[p], nums[q]);
            count.set(key, (count.get(key) || 0) + 1);
        }

        // Check all valid (s, r) pairs where s > r+1 (i.e., s >= r+2)
        for (let s = r + 2; s < n; s++) {
            // We need nums[p]/nums[q] == nums[s]/nums[r]
            // Note the order: it's s/r, not r/s
            const key = getKey(nums[s], nums[r]);
            ans += count.get(key) || 0;
        }
    }

    return ans;
}