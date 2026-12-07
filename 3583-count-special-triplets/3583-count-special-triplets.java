class Solution {
    public int specialTriplets(int[] nums) {
        final int MOD = 1_000_000_007;
        Map<Integer, Long> left = new HashMap<>();
        Map<Integer, Long> right = new HashMap<>();

        // Initialize right map with all elements (initially everything is to the right)
        for (int x : nums) {
            right.put(x, right.getOrDefault(x, 0L) + 1);
        }

        long ans = 0;

        for (int x : nums) {
            // Current element x is now the middle (j), remove it from right
            right.put(x, right.get(x) - 1);

            int target = x * 2; // Value needed on both left and right

            long cntLeft = left.getOrDefault(target, 0L);
            long cntRight = right.getOrDefault(target, 0L);

            // Add triplets with current x as middle
            ans = (ans + (cntLeft * cntRight) % MOD) % MOD;

            // Move x to the left for future iterations
            left.put(x, left.getOrDefault(x, 0L) + 1);
        }

        return (int) ans;
    }
}