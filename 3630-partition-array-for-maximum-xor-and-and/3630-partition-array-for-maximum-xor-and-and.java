class Solution {
    public long maximizeXorAndXor(int[] nums) {
        int n = nums.length;
        int N = 1 << n;
        int[] subAnd = new int[N];
        int[] subXor = new int[N];
        
        // Precompute AND and XOR for every subset
        subAnd[0] = 0; // empty set AND is 0
        subXor[0] = 0;
        for (int mask = 1; mask < N; mask++) {
            int lsb = Integer.numberOfTrailingZeros(mask);
            int prev = mask ^ (1 << lsb);
            subXor[mask] = subXor[prev] ^ nums[lsb];
            subAnd[mask] = (prev == 0) ? nums[lsb] : (subAnd[prev] & nums[lsb]);
        }
        
        long ans = 0;
        for (int bMask = 0; bMask < N; bMask++) {
            int andB = subAnd[bMask];
            int sMask = (N - 1) ^ bMask;          // remaining elements (for A ∪ C)
            int s = subXor[sMask];                // XOR of remaining
            
            // Build linear basis on (nums[i] & ~s) for i in remaining
            int[] basis = new int[31];
            for (int i = 0; i < n; i++) {
                if ((sMask & (1 << i)) != 0) {
                    int v = nums[i] & ~s;
                    for (int bit = 30; bit >= 0; bit--) {
                        if ((v & (1 << bit)) == 0) continue;
                        if (basis[bit] == 0) {
                            basis[bit] = v;
                            break;
                        }
                        v ^= basis[bit];
                    }
                }
            }
            
            // Maximum XOR obtainable from the basis
            int mx = 0;
            for (int bit = 30; bit >= 0; bit--) {
                mx = Math.max(mx, mx ^ basis[bit]);
            }
            
            // x + (s ^ x) = s + 2 * (x & ~s)
            ans = Math.max(ans, (long) andB + s + 2L * mx);
        }
        return ans;
    }
}